package com.finance.traker.service;

import com.finance.traker.entity.Category;
import com.finance.traker.entity.User;
import com.finance.traker.entity.enums.CategoryType;
import com.finance.traker.repository.CategoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Component
public class CategoryInitializer implements CommandLineRunner {
    private final CategoryRepository categoryRepository;

    public CategoryInitializer(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
    private void crearCategoriaGlobalSiNoExiste(String name, CategoryType type, String color, String icon) {
        if (!categoryRepository.existsByNameAndIsDefaultTrue(name)) {
            Category category = new Category();
            category.setName(name);
            category.setCategoryType(type);
            category.setColor(color);
            category.setIcon(icon);
            category.setDefault(true);
            categoryRepository.save(category);
        }
    }

    @Override
    public void run(String... args) throws Exception {
        crearCategoriaGlobalSiNoExiste("Salario", CategoryType.INCOME, "#4CAF50", "bi-cash-stack");
        crearCategoriaGlobalSiNoExiste("Ventas", CategoryType.INCOME, "#81C784", "bi-graph-up");
        crearCategoriaGlobalSiNoExiste("Comida", CategoryType.EXPENSE, "#FF7043", "bi-egg-fried");
        crearCategoriaGlobalSiNoExiste("Transporte", CategoryType.EXPENSE, "#29B6F6", "bi-car-front");
        crearCategoriaGlobalSiNoExiste("Entretenimiento", CategoryType.EXPENSE, "#AB47BC", "bi-controller");
        crearCategoriaGlobalSiNoExiste("Salud", CategoryType.EXPENSE, "#E53935", "bi-heart-pulse");
        crearCategoriaGlobalSiNoExiste("Educación", CategoryType.EXPENSE, "#42A5F5", "bi-book");
        crearCategoriaGlobalSiNoExiste("Servicios", CategoryType.EXPENSE, "#FFA726", "bi-lightning-charge");
        crearCategoriaGlobalSiNoExiste("Otros", CategoryType.EXPENSE, "#9E9E9E", "bi-dots");
        crearCategoriaGlobalSiNoExiste("Compras gustosas", CategoryType.EXPENSE,"Purple", "dulce");




    }

}
