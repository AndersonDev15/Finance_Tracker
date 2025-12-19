package com.finance.traker.entity;

import com.finance.traker.entity.enums.CategoryType;
import jakarta.persistence.*;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.List;

@Entity
@Table(name = "categories")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    private CategoryType categoryType;

    private String color;
    private String icon;

    @Column(name = "is_default")
    private Boolean isDefault = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = true)
    private User user;
    @Column(name = "created_at",updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Transaction> transactions = new ArrayList<>();

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Budget> budgets = new ArrayList<>();

    //constructores

    public Category() {}

    public Category(String name, CategoryType categoryType, String color, String icon, Boolean isDefault) {
        this.name = name;
        this.categoryType = categoryType;
        this.color = color;
        this.icon = icon;
        this.isDefault = isDefault;
    }


    //helper

    public void addTransaction(Transaction transaction){
        if(transactions == null){
            transactions = new ArrayList<>();
        }
        transactions.add(transaction);
        transaction.setCategory(this);
    }
    public void removeTransaction(Transaction transaction){
        if(transactions!=null){
            transactions.remove(transaction);
            transaction.setCategory(null);
        }
    }

    //getter and setter


    public Long getId() {return id;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public CategoryType getCategoryType() {return categoryType;}
    public void setCategoryType(CategoryType categoryType) {this.categoryType = categoryType;}

    public String getColor() {return color;}
    public void setColor(String color) {this.color = color;}

    public String getIcon() {return icon;}
    public void setIcon(String icon) {this.icon = icon;}

    public Boolean getDefault() {return isDefault;}
    public void setDefault(Boolean aDefault) {isDefault = aDefault;}

    public User getUser() {return user;}
    public void setUser(User user) {this.user = user;}

    public LocalDateTime getCreatedAt() {return createdAt;}

    public List<Transaction> getTransactions() {return transactions;}
    public void setTransactions(List<Transaction> transactions) {this.transactions = transactions;}

    public List<Budget> getBudgets() {return budgets;}
    public void setBudgets(List<Budget> budgets) {this.budgets = budgets;}
}
