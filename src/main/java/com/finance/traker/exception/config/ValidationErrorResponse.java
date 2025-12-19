package com.finance.traker.exception.config;

import java.util.List;

public class ValidationErrorResponse {
    private String error;
    private String message;
    private List<String> details;

    public ValidationErrorResponse(String error, String message, List<String> details) {
        this.error = error;
        this.message = message;
        this.details = details;
    }

    public String getError() { return error; }
    public String getMessage() { return message; }
    public List<String> getDetails() { return details; }
}