package com.finance.traker.controller;

import com.finance.traker.dto.TransactionRequest;
import com.finance.traker.dto.TransactionResponse;
import com.finance.traker.entity.Transaction;
import com.finance.traker.entity.User;
import com.finance.traker.repository.UserRepository;
import com.finance.traker.service.TransaccionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransaccionService transaccionService;
    private final UserRepository userRepository;
    public TransactionController(TransaccionService transaccionService, UserRepository userRepository){
        this.transaccionService = transaccionService;
        this.userRepository = userRepository;
    }

    //obtener el usuario autenticado.
    private User getAuthenticatedUser(){
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email).orElseThrow();
    }
    //crear transaction
    @PostMapping
    public ResponseEntity<TransactionResponse>createTransaction(@Valid @RequestBody TransactionRequest request){
        User user = getAuthenticatedUser();
        TransactionResponse response = transaccionService.crearTransaccion(request, user);
        return ResponseEntity.ok(response);
    }
    //listar transacciones
    @GetMapping
    public ResponseEntity<List<TransactionResponse>> getTransaction(){
        User user = getAuthenticatedUser();
        List<TransactionResponse> transactions = transaccionService.listTransaction(user);
        return ResponseEntity.ok(transactions);
    }
    //actualizar transaction
    @PutMapping("/{id}")
    public ResponseEntity<TransactionResponse> updateTransactin(@Valid @PathVariable Long id, @RequestBody TransactionRequest request){
        User user = getAuthenticatedUser();
        return transaccionService.updateTransaction(id,request,user)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //eliminar transaction
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Long id){
        User user = getAuthenticatedUser();
        if(transaccionService.deleteTransaction(id,user)){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }


}
