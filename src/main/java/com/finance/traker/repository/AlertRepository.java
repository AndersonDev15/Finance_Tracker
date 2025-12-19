package com.finance.traker.repository;

import com.finance.traker.entity.Alert;
import com.finance.traker.entity.Budget;
import com.finance.traker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlertRepository extends JpaRepository<Alert,Long> {
    List<Alert> findByUserOrderByCreatedAtDesc(User user);
    boolean existsByUserAndBudget(User user, Budget budget);
}
