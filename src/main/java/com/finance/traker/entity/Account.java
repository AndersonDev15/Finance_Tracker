package com.finance.traker.entity;

import com.finance.traker.entity.enums.AccountType;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    private AccountType accountType; // CASH, BANK, CREDIT_CARD

    private BigDecimal balance;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "created_at",updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Transaction> transactions = new ArrayList<>();

    @OneToMany(mappedBy = "sourceAccount", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Transfer> outgoingTransfers  = new ArrayList<>();
    @OneToMany(mappedBy = "destinationAccount", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Transfer> incomingTransfers = new ArrayList<>();

    //constructores
    public Account() {}

    public Account(String name, AccountType accountType, BigDecimal balance, User user) {
        this.name = name;
        this.accountType = accountType;
        this.balance = balance;
        this.user = user;
    }
    //helpers

    public void addTransaction(Transaction transaction){
        if(transactions == null){
            transactions = new ArrayList<>();
        }
        transactions.add(transaction);
        transaction.setAccount(this);
    }
    public void removeTransaction(Transaction transaction){
        if(transactions!=null){
            transactions.remove(transaction);
            transaction.setAccount(null);
        }
    }

    //getter and setter


    public Long getId() {return id;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public AccountType getAccountType() {return accountType;}
    public void setAccountType(AccountType accountType) {this.accountType = accountType;}

    public BigDecimal getBalance() {return balance;}
    public void setBalance(BigDecimal balance) {this.balance = balance;}

    public User getUser() {return user;}
    public void setUser(User user) {this.user = user;}

    public LocalDateTime getCreatedAt() {return createdAt;}

    public List<Transaction> getTransactions() {return transactions;}
    public void setTransactions(List<Transaction> transactions) {this.transactions = transactions;}


}
