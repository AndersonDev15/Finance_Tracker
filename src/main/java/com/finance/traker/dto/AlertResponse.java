package com.finance.traker.dto;


import java.time.LocalDateTime;

public class AlertResponse {
    private Long id;
    private String message;
    private LocalDateTime createdAt;
    private boolean read;

    public AlertResponse() {
    }

    public AlertResponse(Long id, String message, LocalDateTime createdAt, boolean read) {
        this.id = id;
        this.message = message;
        this.createdAt = createdAt;
        this.read = read;
    }

    public Long getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public boolean isRead() {
        return read;
    }
}
