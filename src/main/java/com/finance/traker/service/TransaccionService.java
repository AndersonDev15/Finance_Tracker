package com.finance.traker.service;

import com.finance.traker.dto.TransactionRequest;
import com.finance.traker.dto.TransactionResponse;
import com.finance.traker.entity.*;
import com.finance.traker.entity.enums.TransactionType;
import com.finance.traker.exception.BudgetExceededException;
import com.finance.traker.exception.InsufficientBalanceException;
import com.finance.traker.exception.ResourceNotFoundException;
import com.finance.traker.exception.UnauthorizedActionException;
import com.finance.traker.repository.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TransaccionService {
    private final TransactionRepository transactionRepository;
    private final CategoryRepository categoryRepository;
    private final AccountRepository accountRepository;
    private final BudgetRepository budgetRepository;

    public TransaccionService(TransactionRepository transactionRepository, CategoryRepository categoryRepository, AccountRepository accountRepository, BudgetRepository budgetRepository) {
        this.transactionRepository = transactionRepository;
        this.categoryRepository = categoryRepository;
        this.accountRepository = accountRepository;
        this.budgetRepository = budgetRepository;

    }

    @Transactional
    public TransactionResponse crearTransaccion (TransactionRequest request, User user){
        //validar categoria
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(()-> new ResourceNotFoundException("Categoria no encontrada"));

        if(category.getUser()!=null && !category.getUser().getId().equals(user.getId())){
            throw new UnauthorizedActionException("No puedes usar una categoria que no te pertenece");
        }
        //validar cuenta
        Account account = accountRepository.findById(request.getAccountId())
                .orElseThrow(()->new ResourceNotFoundException("Cuenta no encontrada"));
        if(!account.getUser().getId().equals(user.getId())){
            throw new UnauthorizedActionException("No tienes permisos para usar esta cuenta");
        }


        //validar saldo suficiente
        if(request.getTransactionType() == TransactionType.EXPENSE &&
                account.getBalance().compareTo(request.getAmount())<0){
            throw new InsufficientBalanceException("Saldo insuficiente en la cuenta");
        }
        //validar presupuesto en caso de expense

        if(request.getTransactionType()==TransactionType.EXPENSE){
            LocalDate date = request.getDate();
            int month = date.getMonthValue();
            int year = date.getYear();

            //verificar si existe un presupuesto para la categoria
            Budget budget = budgetRepository.findByUserAndCategoryAndMonthAndYear(user,category,month,year)
                    .orElse(null);
            if(budget!=null){
                BigDecimal totalSpent = transactionRepository.sumExpensesByCategoryAndMonth(
                        user.getId(),
                        category.getId(),
                        month,
                        year
                ).add(request.getAmount());
                if(totalSpent.compareTo(budget.getAmount())>0){
                    throw new BudgetExceededException("Has superado el presupuesto para esta categoría");
                }
            }
        }



        //crear la transaccion
        Transaction transaction = new Transaction();
        transaction.setAmount(request.getAmount());
        transaction.setDescription(request.getDescription());
        transaction.setDate(request.getDate());
        transaction.setTransactionType(request.getTransactionType());
        transaction.setCategory(category);
        transaction.setAccount(account);
        transaction.setUser(user);

        //actualizar balance
        if(request.getTransactionType()== TransactionType.INCOME){
            account.setBalance(account.getBalance().add(request.getAmount()));
        }else{
            account.setBalance(account.getBalance().subtract(request.getAmount()));
        }
        transactionRepository.save(transaction);
        accountRepository.save(account);

        return mapToResponse(transaction);

    }
    //listar Transacciones
    @Transactional(readOnly = true)
    public List<TransactionResponse> listTransaction(User user){
        return transactionRepository.findByUserOrderByDateDesc(user)
                .stream().map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public Optional<TransactionResponse> updateTransaction(Long id, TransactionRequest request, User user){
        return transactionRepository.findById(id)
               // .filter(transaction -> transaction.getUser().getId().equals(user.getId()))
                .map(t-> {
                    if(!t.getUser().getId().equals(user.getId())){
                        throw new UnauthorizedActionException("No puedes modificar Transaccioenes ajenas");
                    }
                    //revertir
                    Account oldAccount = t.getAccount();
                    BigDecimal oldAmount = t.getAmount();
                    TransactionType oldTransaction = t.getTransactionType();


                    if(oldTransaction == TransactionType.INCOME){
                        oldAccount.setBalance(oldAccount.getBalance().subtract(oldAmount));
                    }else {
                        oldAccount.setBalance(oldAccount.getBalance().add(oldAmount));
                    }

                    //nueva cuenta

                    Account newAccount = accountRepository.findById(request.getAccountId())
                                    .orElseThrow(()->new ResourceNotFoundException("Cuenta no encontrada"));
                    if(!newAccount.getUser().getId().equals(user.getId())){
                        throw new UnauthorizedActionException("No puedes usar una cuenta que no te pertenece");
                    }


                    //validar que sea un gasto
                    if(request.getTransactionType() == TransactionType.EXPENSE
                            && newAccount.getBalance().compareTo(request.getAmount())<0){
                        throw new InsufficientBalanceException("El saldo es insuficiente en esta cuenta");
                    }

                    //validar categoria
                    Category category = categoryRepository.findById(request.getCategoryId())
                            .orElseThrow(()->new ResourceNotFoundException("Cuenta no encontrada"));
                    if(category.getUser()!=null && !category.getUser().getId().equals(user.getId()))
                        throw new UnauthorizedActionException("No puedes usar una categoría que no te pertenece");



                    //aplicar el nuevo cambio
                    if(request.getTransactionType() == TransactionType.INCOME){
                        newAccount.setBalance(newAccount.getBalance().add(request.getAmount()));
                    }else {
                        newAccount.setBalance(newAccount.getBalance().subtract(request.getAmount()));
                    }

                    //Actualizar campos
                    t.setAmount(request.getAmount());
                    t.setDescription(request.getDescription());
                    t.setDate(request.getDate());
                    t.setTransactionType(request.getTransactionType());
                    t.setCategory(category);
                    t.setAccount(newAccount);

                    accountRepository.save(oldAccount);
                    accountRepository.save(newAccount);
                    transactionRepository.save(t);
                    return mapToResponse(t);
                });


    }

    @Transactional
    public boolean deleteTransaction(Long id, User user){
        return transactionRepository.findById(id)

                .map(t->{
                    if(!t.getUser().getId().equals(user.getId())){
                        throw new UnauthorizedActionException("No puedes eliminar transacciones ajenas");
                    }
                    Account account = t.getAccount();
                    if(t.getTransactionType()==TransactionType.INCOME){
                        account.setBalance(account.getBalance().subtract(t.getAmount()));
                    }else{
                        account.setBalance(account.getBalance().add(t.getAmount()));
                    }

                    transactionRepository.delete(t);
                    accountRepository.save(account);

                    return true;
                }).orElseThrow(() -> new ResourceNotFoundException("Transacción no encontrada"));
    }

    //mapear las respuestas
    private TransactionResponse mapToResponse(Transaction transaction){
        TransactionResponse transactionResponse = new TransactionResponse();
        transactionResponse.setId(transaction.getId());
        transactionResponse.setAmount(transaction.getAmount());
        transactionResponse.setDescription(transaction.getDescription());
        transactionResponse.setDate(transaction.getDate());
        transactionResponse.setTransactionType(transaction.getTransactionType());

        if (transaction.getCategory() != null) {
            transactionResponse.setCategoryName(transaction.getCategory().getName());
        } else if (transaction.getTransactionType() == TransactionType.TRANSFER) {
            transactionResponse.setCategoryName("Transferencia");
        } else {
            transactionResponse.setCategoryName(null);
        }

        transactionResponse.setAccountName(
                transaction.getAccount() != null ? transaction.getAccount().getName() : null
        );
        return transactionResponse;

    }


}
