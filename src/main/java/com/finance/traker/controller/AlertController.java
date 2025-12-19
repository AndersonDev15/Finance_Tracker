package com.finance.traker.controller;

import com.finance.traker.dto.AlertResponse;
import com.finance.traker.entity.Alert;
import com.finance.traker.entity.User;
import com.finance.traker.repository.UserRepository;
import com.finance.traker.service.AlertService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/alerts")
public class AlertController {
    private final AlertService alertService;
    private final UserRepository userRepository;

    public AlertController(AlertService alertService, UserRepository userRepository) {
        this.alertService = alertService;
        this.userRepository = userRepository;
    }
    private User getAuthenticatedUser(){
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email).orElseThrow();
    }
    @GetMapping
    public ResponseEntity<List<AlertResponse>> listAlert(){
        User user = getAuthenticatedUser();
        List<AlertResponse> alerts = alertService.listAlert(user)
                .stream().map(alert -> new AlertResponse(
                        alert.getId(),
                        alert.getMessage(),
                        alert.getCreatedAt(),
                        alert.isRead()
                ))
                .collect(Collectors.toList());
        return ResponseEntity.ok(alerts);

    }

}
