package com.finance.traker.controller;

import com.finance.traker.dto.TranferRequest;
import com.finance.traker.dto.TranferResponse;
import com.finance.traker.entity.User;
import com.finance.traker.repository.UserRepository;
import com.finance.traker.service.TranferService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transfers")
public class TransferController {
    private final TranferService tranferService;
    private final UserRepository userRepository;

    public TransferController(TranferService tranferService, UserRepository userRepository) {
        this.tranferService = tranferService;
        this.userRepository = userRepository;
    }

    private User getAuthenticatedUser(){
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email).orElseThrow();
    }

    @PostMapping
    public ResponseEntity<TranferResponse> transfer(@Valid @RequestBody TranferRequest request){
        User user = getAuthenticatedUser();
        TranferResponse response = tranferService.makeTranfer(user, request);
        return ResponseEntity.ok(response);
    }

}
