package com.finance.traker.dto;

import com.finance.traker.entity.enums.AccountType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AccountResponse {
    private Long id;
    private String name;
    private AccountType accountType;
    private BigDecimal balance;
    private LocalDateTime createAt;

    public AccountResponse() {
    }
    public AccountResponse(Long id, String name, AccountType accountType, BigDecimal balance, LocalDateTime createAt) {
        this.id = id;
        this.name = name;
        this.accountType = accountType;
        this.balance = balance;
        this.createAt = createAt;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public BigDecimal getBalance() {
        return balance;
    }
}
