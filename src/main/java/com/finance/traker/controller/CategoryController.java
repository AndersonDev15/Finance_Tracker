package com.finance.traker.controller;

import com.finance.traker.dto.CategoryRequest;
import com.finance.traker.dto.CategoryResponse;
import com.finance.traker.entity.Category;
import com.finance.traker.entity.User;
import com.finance.traker.repository.UserRepository;
import com.finance.traker.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;
    private final UserRepository userRepository;

    public CategoryController(CategoryService categoryService, UserRepository userRepository) {
        this.categoryService = categoryService;
        this.userRepository = userRepository;
    }

    private User getAuthenticatedUser(){
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email).orElseThrow();
    }

    @GetMapping
    public ResponseEntity<List<CategoryResponse>> getCategorias(){
        User user = getAuthenticatedUser();
        List<CategoryResponse> categories = categoryService.listCategories(user);
        return ResponseEntity.ok(categories);
    }
    @PostMapping
    public ResponseEntity<CategoryResponse> createCategory(@Valid @RequestBody CategoryRequest request){
        User user = getAuthenticatedUser();
        CategoryResponse saved = categoryService.createCategory(request,user);
        return ResponseEntity.ok(saved);
    }
    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponse> updateCategory (@PathVariable Long id, @RequestBody CategoryRequest request){
        User user = getAuthenticatedUser();
        return categoryService.update(id,request,user)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id){
        User user = getAuthenticatedUser();
        if(categoryService.deleteCategory(id,user)){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.noContent().build();
    }

}
