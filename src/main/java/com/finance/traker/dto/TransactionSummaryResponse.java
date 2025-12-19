package com.finance.traker.dto;

import com.finance.traker.entity.Budget;

import java.math.BigDecimal;
import java.util.List;

public class TransactionSummaryResponse {
    private String month;
    private BigDecimal totalIncome;
    private BigDecimal totalExpense;
    private BigDecimal balance;
    private double savingRate;
    private String financialHealth;
    private List<BudgetResponse> budgets;

    public TransactionSummaryResponse(String month, BigDecimal totalIncome, BigDecimal totalExpense, BigDecimal balance, double savingRate, String financialHealth, List<BudgetResponse>  budgets) {
        this.month = month;
        this.totalIncome = totalIncome;
        this.totalExpense = totalExpense;
        this.balance = balance;
        this.savingRate = savingRate;
        this.financialHealth = financialHealth;
        this.budgets = budgets;
    }

    public String getMonth() {
        return month;
    }

    public BigDecimal getTotalIncome() {
        return totalIncome;
    }

    public BigDecimal getTotalExpense() {
        return totalExpense;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public double getSavingRate() {
        return savingRate;
    }

    public String getFinancialHealth() {
        return financialHealth;
    }

    public List<BudgetResponse> getBudgets() {
        return budgets;
    }
}
