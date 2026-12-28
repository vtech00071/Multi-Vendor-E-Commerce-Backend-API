package com.example.vendr.exceptions;

public class UserLocationAlreadyExistsException extends RuntimeException {
    public UserLocationAlreadyExistsException(String message) {
        super(message);
    }
}
