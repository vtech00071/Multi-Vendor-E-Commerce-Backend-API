package com.example.vendr.exceptions;

public class UserLocationNotFoundException extends RuntimeException {
    public UserLocationNotFoundException(String message) {
        super(message);
    }
}
