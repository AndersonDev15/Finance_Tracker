package com.finance.traker.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TranferResponse {
    private Long id;
    private String sourceAccountName;
    private String destinationAccountName;
    private BigDecimal amount;
    private LocalDateTime createdAt;

    public TranferResponse() {
    }

    public TranferResponse(Long id, String sourceAccountName, String destinationAccountName, BigDecimal amount, LocalDateTime createdAt) {
        this.id = id;
        this.sourceAccountName = sourceAccountName;
        this.destinationAccountName = destinationAccountName;
        this.amount = amount;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getSourceAccountName() {
        return sourceAccountName;
    }

    public String getDestinationAccountName() {
        return destinationAccountName;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
