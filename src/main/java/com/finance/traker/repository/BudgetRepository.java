package com.finance.traker.repository;

import com.finance.traker.entity.Budget;
import com.finance.traker.entity.Category;
import com.finance.traker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BudgetRepository extends JpaRepository<Budget,Long> {
    //obtener los presupuestos de un usuario
    List<Budget> findByUser(User user);

    // Buscar presupuesto por usuario, categoría, mes y año
    Optional<Budget> findByUserAndCategoryAndMonthAndYear (User user, Category category, int month, int year);
    boolean existsByUserAndCategoryAndMonthAndYear(User user, Category category, int month, int year);

    List<Budget> findByUserAndMonthAndYear(User user, int month, int year);

}
