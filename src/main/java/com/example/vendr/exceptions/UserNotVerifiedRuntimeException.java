package com.example.vendr.exceptions;

public class UserNotVerifiedRuntimeException extends RuntimeException {
    public UserNotVerifiedRuntimeException(String message) {
        super(message);
    }
}
