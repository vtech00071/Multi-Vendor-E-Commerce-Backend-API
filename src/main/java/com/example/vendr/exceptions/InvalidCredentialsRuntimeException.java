package com.example.vendr.exceptions;

public class InvalidCredentialsRuntimeException extends RuntimeException {
    public InvalidCredentialsRuntimeException(String message) {
        super(message);
    }
}
