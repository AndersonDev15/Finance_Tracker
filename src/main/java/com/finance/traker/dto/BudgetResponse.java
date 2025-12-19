package com.finance.traker.dto;

import java.math.BigDecimal;

public class BudgetResponse {
    private Long id;
    private int year;
    private int month;
    private String categoryName;
    private BigDecimal amount;
    private BigDecimal spent;
    private BigDecimal progess;
    private String status;

    public BudgetResponse(Long id, int year, int month, String categoryName, BigDecimal amount, BigDecimal spent, BigDecimal progess, String status) {
        this.id = id;
        this.year = year;
        this.month = month;
        this.categoryName = categoryName;
        this.amount = amount;
        this.spent = spent;
        this.progess = progess;
        this.status = status;
    }

    //getter

    public Long getId() {
        return id;
    }

    public int getYear() {
        return year;
    }

    public int getMonth() {
        return month;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public BigDecimal getSpent() {
        return spent;
    }

    public BigDecimal getProgess() {
        return progess;
    }

    public String getStatus() {
        return status;
    }
}
