package com.finance.traker.controller;

import com.finance.traker.dto.AccountRequest;
import com.finance.traker.dto.AccountResponse;
import com.finance.traker.entity.User;
import com.finance.traker.repository.UserRepository;
import com.finance.traker.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private final AccountService accountService;
    private final UserRepository userRepository;

    public AccountController(AccountService accountService, UserRepository userRepository) {
        this.accountService = accountService;
        this.userRepository = userRepository;
    }

    private User getAuthenticatedUser(){
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email).orElseThrow();
    }
    //crear
    @PostMapping
    public ResponseEntity<AccountResponse> createAccount(@Valid @RequestBody AccountRequest request){
        User user = getAuthenticatedUser();
        AccountResponse accountResponse = accountService.createAccount(request,user);
        return ResponseEntity.ok(accountResponse);
    }
    //listar
    @GetMapping
    public ResponseEntity<List<AccountResponse>> listAccount(){
        User user = getAuthenticatedUser();
        List<AccountResponse> responses = accountService.listAccount(user);
        return ResponseEntity.ok(responses);
    }

    //actualizar
    @PutMapping("/{id}")
    public ResponseEntity<AccountResponse> updateAccount(@PathVariable Long id, @RequestBody AccountRequest request){
        User user = getAuthenticatedUser();
        return accountService.updateAccount(id,request,user)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccount(@PathVariable Long id){
        User user = getAuthenticatedUser();
        if(accountService.deleteAccount(id,user)){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.noContent().build();
    }

}
