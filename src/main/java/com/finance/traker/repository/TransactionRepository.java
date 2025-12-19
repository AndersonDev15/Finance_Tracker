package com.finance.traker.repository;

import com.finance.traker.entity.Account;
import com.finance.traker.entity.Category;
import com.finance.traker.entity.Transaction;
import com.finance.traker.entity.User;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;


public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByUserId(Long userId);
    List<Transaction> findByCategory(Category category);
    List<Transaction> findByAccount(Account account);
    List<Transaction> findByUserAndDateBetween(User user, LocalDate start, LocalDate end);
    @Query("""
    SELECT t.transactionType, COALESCE(SUM(t.amount), 0)
    FROM Transaction t
    WHERE t.user.id = :userId
      AND YEAR(t.date) = :year
      AND MONTH(t.date) = :month
    GROUP BY t.transactionType
""")
    List<Object[]> getMonthlySummary(Long userId, int year, int month);

    //gastado por categoria en un mes dado
    @Query("""
    SELECT COALESCE(SUM(t.amount), 0)
    FROM Transaction t
    WHERE t.user.id = :userId
      AND t.category.id = :categoryId
      AND t.transactionType = 'EXPENSE'
      AND YEAR(t.date) = :year
      AND MONTH(t.date) = :month
""")
    BigDecimal sumExpensesByCategoryAndMonth(Long userId, Long categoryId, int month, int year);
    List<Transaction> findByUserOrderByDateDesc(User user);


}
