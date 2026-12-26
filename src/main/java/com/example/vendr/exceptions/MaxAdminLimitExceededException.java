package com.example.vendr.exceptions;

public class MaxAdminLimitExceededException extends RuntimeException {
    public MaxAdminLimitExceededException(String message) {
        super(message);
    }
}
