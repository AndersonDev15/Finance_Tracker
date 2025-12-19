package com.finance.traker.exception;

public class InsufficientBalanceException extends RuntimeException{
    public InsufficientBalanceException (String message){
        super(message);
    }
}
