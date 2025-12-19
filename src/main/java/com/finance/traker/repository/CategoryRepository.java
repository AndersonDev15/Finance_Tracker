package com.finance.traker.repository;

import com.finance.traker.entity.Category;
import com.finance.traker.entity.User;
import com.finance.traker.entity.enums.CategoryType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category ,Long> {
    List<Category> findByUser(User user);
    long countByIsDefaultTrue();
    boolean existsByNameAndIsDefaultTrue(String name);

    @Query("SELECT c FROM Category c WHERE c.isDefault = true OR c.user = :user")
    List<Category> findAllByUserIncludingDefault(@Param("user") User user);
    // Verifica si existe una categoría (propia o por defecto) con el mismo nombre y tipo
    @Query("""
    SELECT CASE WHEN COUNT(c) > 0 THEN TRUE ELSE FALSE END
    FROM Category c
    WHERE c.name = :name
      AND c.categoryType = :type
      AND (c.user.id = :userId OR c.isDefault = TRUE)
""")
    boolean existsByNameAndTypeIncludingDefault(@Param("name") String name,
                                                @Param("type") CategoryType type,
                                                @Param("userId") Long userId);
}
