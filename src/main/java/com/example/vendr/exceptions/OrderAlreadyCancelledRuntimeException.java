package com.example.vendr.exceptions;

public class OrderAlreadyCancelledRuntimeException extends RuntimeException {
    public OrderAlreadyCancelledRuntimeException(String message) {
        super(message);
    }
}
