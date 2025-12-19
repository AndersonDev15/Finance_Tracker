package com.finance.traker.controller;

import com.finance.traker.dto.TransactionSummaryResponse;
import com.finance.traker.entity.User;
import com.finance.traker.repository.UserRepository;
import com.finance.traker.service.SummaryService;
import com.finance.traker.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.YearMonth;
import java.util.Map;

@RestController
@RequestMapping("/api/summary")
public class SummaryController {
    private final SummaryService summaryService;
    private final UserRepository userRepository;

    public SummaryController(SummaryService summaryService, UserRepository userRepository) {
        this.summaryService = summaryService;
        this.userRepository = userRepository;
    }

    //obtener el usuario autenticado
    private User getAuthenticatedUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }



    @GetMapping
    public ResponseEntity<TransactionSummaryResponse> getSummaryByMonth(
                                                        @RequestParam(required = false) Integer year,
                                                        @RequestParam(required = false) Integer month){
        User user = getAuthenticatedUser();

        //sino se envian parametros, utiliza el actual
        YearMonth current = YearMonth.now();
        int selectedYear  = (year != null) ? year : current.getYear();
        int  selectedMonth  = (month != null) ? month : current.getMonthValue();

        //validar rango de mes
        if (selectedMonth < 1 || selectedMonth > 12) {
           throw new IllegalArgumentException("El mes debe estar entre 1 y 12");
        }
        TransactionSummaryResponse summary = summaryService.getMonthlySummary(user,selectedYear,selectedMonth);
        return ResponseEntity.ok(summary);

    }

}
