package com.finance.traker.dto;

import com.finance.traker.entity.Account;
import com.finance.traker.entity.enums.AccountType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class AccountRequest {
    @NotBlank(message = "El nombre de la cuenta es obligatorio")
    private String name;
    @NotNull(message = "El tipo de cuenta es obligatorio")
    private AccountType accountType;
    @NotNull(message = "el balance es obligatorio")
    @DecimalMin(value = "0.00", message = "El saldo no puede ser negativo")
    private BigDecimal balance;

    public AccountRequest() {}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
