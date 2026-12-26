package com.example.vendr.exceptions;

public class InvalidPasswordRuntimeException extends RuntimeException {
    public InvalidPasswordRuntimeException(String message) {
        super(message);
    }
}
