package com.finance.traker.entity;

import com.finance.traker.entity.enums.TransactionType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "transaccion")

public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private BigDecimal amount;
    private String description;
    @Column(nullable = false)
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    private TransactionType transactionType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = true)
    private Category category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id",nullable = false)
    private Account account;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    //constructores

    public Transaction() {}

    public Transaction(BigDecimal amount, String description, TransactionType transactionType, Category category, Account account, User user, LocalDate date) {
        this.amount = amount;
        this.description = description;
        this.transactionType = transactionType;
        this.category = category;
        this.account = account;
        this.user = user;
        this.date = date;
    }

    //constructor para tranferencias
    public static Transaction transfer(BigDecimal amount, String description,
                                       Account account, User user) {
        Transaction transaction = new Transaction();
        transaction.setAmount(amount);
        transaction.setDescription(description);
        transaction.setTransactionType(TransactionType.TRANSFER);
        transaction.setCategory(null);
        transaction.setAccount(account);
        transaction.setUser(user);
        transaction.setDate(LocalDate.now());
        return transaction;
    }

    //getter and setter

    public Long getId() {
        return id;
    }

    public BigDecimal getAmount() {return amount;}
    public void setAmount(BigDecimal amount) {this.amount = amount;}

    public String getDescription() {return description;}
    public void setDescription(String description) {this.description = description;}

    public LocalDate getDate() {return date;}
    public void setDate(LocalDate date) {this.date = date;}

    public TransactionType getTransactionType() {return transactionType;}
    public void setTransactionType(TransactionType transactionType) {this.transactionType = transactionType;}

    public Category getCategory() {return category;}
    public void setCategory(Category category) {this.category = category;}

    public Account getAccount() {return account;}
    public void setAccount(Account account) {this.account = account;}

    public User getUser() {return user;}
    public void setUser(User user) {this.user = user;}
}
