package com.finance.traker.exception;

public class IllegalOperationException extends RuntimeException{
    public IllegalOperationException(String message){
        super(message);
    }
}
