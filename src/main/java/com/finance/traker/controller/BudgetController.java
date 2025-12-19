package com.finance.traker.controller;

import com.finance.traker.dto.BudgetRequest;
import com.finance.traker.dto.BudgetResponse;
import com.finance.traker.entity.User;
import com.finance.traker.repository.UserRepository;
import com.finance.traker.service.BudgetService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/budgets")
public class BudgetController {
    private final BudgetService budgetService;
    private final UserRepository userRepository;

    public BudgetController(BudgetService budgetService, UserRepository userRepository) {
        this.budgetService = budgetService;
        this.userRepository = userRepository;
    }

    //obtener el usuario autenticado
    private User getAuthenticatedUser(){
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    //crear o actualizar
    @PostMapping
    public ResponseEntity<BudgetResponse> saveBudget(@Valid @RequestBody BudgetRequest request){
        User user = getAuthenticatedUser();
        BudgetResponse response = budgetService.saveBudget(request,user);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BudgetResponse> updateBudbet(@PathVariable  Long id , @Valid @RequestBody BudgetRequest request){
        User user = getAuthenticatedUser();
        BudgetResponse response = budgetService.updateBudget(id,request,user);
        return ResponseEntity.ok(response);
    }

    //listar presupuestos
    @GetMapping
    public ResponseEntity<List<BudgetResponse>> listBudget(){
        User user = getAuthenticatedUser();
        List<BudgetResponse> responses = budgetService.getBudget(user);
        return ResponseEntity.ok(responses);
    }

    //eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBudget(@PathVariable Long id){
        User user = getAuthenticatedUser();
        budgetService.deleteBudget(id,user);
        return ResponseEntity.noContent().build();
    }
}
