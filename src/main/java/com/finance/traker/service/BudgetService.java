package com.finance.traker.service;

import com.finance.traker.dto.BudgetRequest;
import com.finance.traker.dto.BudgetResponse;
import com.finance.traker.entity.Budget;
import com.finance.traker.entity.Category;
import com.finance.traker.entity.User;
import com.finance.traker.exception.BudgetExceededException;
import com.finance.traker.exception.DuplicateResourceException;
import com.finance.traker.exception.ResourceNotFoundException;
import com.finance.traker.exception.UnauthorizedActionException;
import com.finance.traker.repository.BudgetRepository;
import com.finance.traker.repository.CategoryRepository;
import com.finance.traker.repository.TransactionRepository;
import com.finance.traker.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BudgetService {
    private final BudgetRepository budgetRepository;
    private final CategoryRepository categoryRepository;
    private final TransactionRepository transactionRepository;
    private final AlertService alertService;

    public BudgetService(BudgetRepository budgetRepository, CategoryRepository categoryRepository, TransactionRepository transactionRepository, AlertService alertService) {
        this.budgetRepository = budgetRepository;
        this.categoryRepository = categoryRepository;
        this.transactionRepository = transactionRepository;
        this.alertService = alertService;
    }




    //crear
    @Transactional
    public BudgetResponse saveBudget (BudgetRequest request, User user){
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(()->new ResourceNotFoundException("Categoria no encontrada"));
        if(category.getUser()!=null && !category.getUser().getId().equals(user.getId())){
            throw new UnauthorizedActionException("No puedes asignar presupuesto a categorías ajenas");
        }
        boolean exists = budgetRepository.existsByUserAndCategoryAndMonthAndYear(
                user,category,request.getMonth(), request.getYear()
        );
        if (exists) {
            throw new DuplicateResourceException("Ya existe un presupuesto para esta categoría en el periodo especificado");
        }
        Budget budget = new Budget();
        budget.setUser(user);
        budget.setCategory(category);
        budget.setMonth(request.getMonth());
        budget.setYear(request.getYear());
        budget.setAmount(request.getAmount());
        budgetRepository.save(budget);
        return mapToResponse(budget,user);
    }

    //listar
    @Transactional(readOnly = true)
    public List<BudgetResponse> getBudget(User user){
        return budgetRepository.findByUser(user)
                .stream().map(budget -> mapToResponse(budget,user))
                .collect(Collectors.toList());
    }

    //actualizar
    @Transactional
    public BudgetResponse updateBudget(Long id, BudgetRequest request, User user) {
        Budget budget = budgetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Presupuesto no encontrado"));

        if (!budget.getUser().getId().equals(user.getId())) {
            throw new UnauthorizedActionException("No puedes modificar presupuestos ajenos");
        }

        if (request.getAmount() == null) {
            throw new IllegalArgumentException("El monto del presupuesto no puede ser nulo");
        }

        budget.setAmount(request.getAmount());
        budgetRepository.save(budget);

        return mapToResponse(budget, user);
    }

    //eliminar presupuesto
    @Transactional
    public void deleteBudget (Long id, User user){
        Budget budget = budgetRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Presupuesto no encontrado"));
        if(!budget.getUser().getId().equals(user.getId())){
            throw new UnauthorizedActionException("No tienes permiso para eliminar este presupuesto");
        }
        budgetRepository.delete(budget);

    }


    public BudgetResponse mapToResponse(Budget budget, User user){
        BigDecimal totalSpent = transactionRepository.sumExpensesByCategoryAndMonth(
                user.getId(),
                budget.getCategory().getId(),
                budget.getMonth(),
                budget.getYear()

        );
        BigDecimal amount = budget.getAmount();
        BigDecimal progress = (amount.compareTo(BigDecimal.ZERO)>0)
                ? totalSpent.multiply(BigDecimal.valueOf(100)).divide(amount,2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;

        //estado
        String status;
        if(progress.compareTo(BigDecimal.valueOf(100))>0){
            status = "Superado";
            //throw new BudgetExceededException("Has superado el presupuesto para esta categoria");
        } else if (progress.compareTo(BigDecimal.valueOf(80))>=0) {
            status  = "Casi completo";
            //generar alerta
            if(!alertService.existByUserAndBuget(user, budget)){
                alertService.createAlert(
                        user,
                        budget,
                        "Has alcanzado el 80% del presupuesto para la categoría: " + budget.getCategory().getName());

            }

        }else {
            status = "En curso";
        }


        return new BudgetResponse(
                budget.getId(),
                budget.getYear(),
                budget.getMonth(),
                budget.getCategory().getName(),
                budget.getAmount(),
                totalSpent,
                progress,
                status

        );

    }

}
