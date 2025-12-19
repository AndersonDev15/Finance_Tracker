package com.finance.traker.service;

import com.finance.traker.dto.BudgetRequest;
import com.finance.traker.dto.BudgetResponse;
import com.finance.traker.dto.TransactionSummaryResponse;
import com.finance.traker.entity.Budget;
import com.finance.traker.entity.Transaction;
import com.finance.traker.entity.User;
import com.finance.traker.entity.enums.TransactionType;
import com.finance.traker.repository.BudgetRepository;
import com.finance.traker.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class SummaryService {

    private final TransactionRepository transactionRepository;
    private final BudgetRepository budgetRepository;
    private final BudgetService budgetService;
    public SummaryService(TransactionRepository transactionRepository, BudgetRepository budgetRepository, BudgetService budgetService){
        this.transactionRepository = transactionRepository;
        this.budgetRepository = budgetRepository;
        this.budgetService = budgetService;
    }
    public TransactionSummaryResponse getMonthlySummary(User user, int year, int month){


        //consultar las transacciones
        List<Object[]> transactions = transactionRepository
                .getMonthlySummary(user.getId(),year,month);

        //resultados de totales
        BigDecimal totalIncome = totalAmount(transactions, TransactionType.INCOME);
        BigDecimal totalExpense = totalAmount(transactions, TransactionType.EXPENSE);

        // calcular balance
        BigDecimal balance = totalIncome.subtract(totalExpense);

        //porcentaje de ahorro
        double savingsRate = calculateSavingsRate(totalIncome,balance);

        //salud financiera
        String financialHealth = getFinancialHealth(savingsRate);

        //formato fecha
        YearMonth SelectMonth = YearMonth.of(year,month);
        String monthYear = formatMonthYear(SelectMonth);

        //presupuestos
        List<Budget> budgets = budgetRepository.findByUserAndMonthAndYear(user,month,year);
        List<BudgetResponse> budgetResponses   = budgets.stream()
                .map(budget ->  budgetService.mapToResponse(budget, user))
                .collect(Collectors.toList());
        if(transactions.isEmpty() && budgets.isEmpty()){
            return new TransactionSummaryResponse(
                    monthYear,
                    BigDecimal.ZERO,
                    BigDecimal.ZERO,
                    BigDecimal.ZERO,
                    0.0,
                    "Sin datos",
                    Collections.emptyList()
            );
        }

        return new TransactionSummaryResponse(
                monthYear,totalIncome, totalExpense,balance,savingsRate,financialHealth,budgetResponses
        );

    }

    //contar los ingresos
    private BigDecimal totalAmount (List<Object[]> results, TransactionType type){
        return results.stream()
                .filter(result->type.equals(result[0]))
                .map(result->(BigDecimal)result[1])
                .findFirst()
                .orElse(BigDecimal.ZERO);

    }


    //calcular porcentaje de ahorro
    private double calculateSavingsRate (BigDecimal income, BigDecimal balance){
        return income.compareTo(BigDecimal.ZERO)>0
                ? balance.divide(income,4, RoundingMode.HALF_DOWN)
                  .multiply(new BigDecimal("100")).doubleValue()
                : 0.0;
    }

    private String getFinancialHealth(double savingsRate){
        if(savingsRate>=20) return "Excelente";
        if(savingsRate>=10) return "Buena";
        if(savingsRate>=0) return "Necesita Mejorar";
        return "Negativa";
    }
    private String formatMonthYear(YearMonth yearMonth){
        String month = yearMonth.getMonth().getDisplayName(TextStyle.FULL, new Locale("es"));
        return Character.toUpperCase(month.charAt(0)) + month.substring(1) + " " + yearMonth.getYear();
    }
}
