package com.finance.traker.service;

import com.finance.traker.entity.Alert;
import com.finance.traker.entity.Budget;
import com.finance.traker.entity.User;
import com.finance.traker.repository.AlertRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AlertService {
    private final AlertRepository alertRepository;
    public AlertService(AlertRepository alertRepository){
        this.alertRepository = alertRepository;
    }
    public void createAlert(User user, Budget budget, String message){
        Alert alert = new Alert(user,budget,message);
        alertRepository.save(alert);
    }
    public List<Alert> listAlert(User user){
        return alertRepository.findByUserOrderByCreatedAtDesc(user);
    }

    public boolean existByUserAndBuget(User user, Budget budget){
        return alertRepository.existsByUserAndBudget(user,budget);
    }

}
