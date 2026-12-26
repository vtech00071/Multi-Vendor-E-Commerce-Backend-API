package com.example.vendr.exceptions;

public class ExpiredOtpRuntimeException extends RuntimeException {
    public ExpiredOtpRuntimeException(String message) {
        super(message);
    }
}
