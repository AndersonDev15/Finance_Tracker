package com.finance.traker.exception;

public class BudgetExceededException extends RuntimeException{
    public BudgetExceededException(String message){
        super(message);
    }
}
