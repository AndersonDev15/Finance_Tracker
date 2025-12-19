package com.finance.traker.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "budget",
        uniqueConstraints = @UniqueConstraint(columnNames = {"user_id","category_id","month","year"}))
public class Budget {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int month;
    private int year;
    @Column(nullable = false)
    private BigDecimal amount;

    //relaciones
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Column(name = "creat_at")
    private LocalDateTime createdAt = LocalDateTime.now();
    @Column(name = "update_at")
    private LocalDateTime updatedAt = LocalDateTime.now();

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public Budget(){}

    public Long getId() {return id;}

    public int getMonth() {return month;}
    public void setMonth(int month) {this.month = month;}

    public int getYear() {return year;}
    public void setYear(int year) {this.year = year;}

    public BigDecimal getAmount() {return amount;}
    public void setAmount(BigDecimal amount) {this.amount = amount;}

    public User getUser() {return user;}
    public void setUser(User user) {this.user = user;}

    public Category getCategory() {return category;}
    public void setCategory(Category category) {this.category = category;}

    public LocalDateTime getCreatedAt() {return createdAt;}
    public void setCreatedAt(LocalDateTime createdAt) {this.createdAt = createdAt;}

    public LocalDateTime getUpdatedAt() {return updatedAt;}
    public void setUpdatedAt(LocalDateTime updatedAt) {this.updatedAt = updatedAt;}
}
