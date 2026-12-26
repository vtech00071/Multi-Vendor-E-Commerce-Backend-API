package com.example.vendr.exceptions;

public class InvalidRatingRuntimeException extends RuntimeException {
    public InvalidRatingRuntimeException(String message) {
        super(message);
    }
}
