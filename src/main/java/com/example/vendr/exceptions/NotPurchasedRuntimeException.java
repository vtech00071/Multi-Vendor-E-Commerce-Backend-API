package com.example.vendr.exceptions;

public class NotPurchasedRuntimeException extends RuntimeException {
    public NotPurchasedRuntimeException(String message) {
        super(message);
    }
}
