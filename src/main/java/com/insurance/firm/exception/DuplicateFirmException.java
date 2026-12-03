package com.insurance.firm.exception;

public class DuplicateFirmException extends RuntimeException{
    public DuplicateFirmException( String message) {
        super(message);
    }
}
