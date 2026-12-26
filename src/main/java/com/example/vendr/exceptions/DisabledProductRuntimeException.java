package com.example.vendr.exceptions;

public class DisabledProductRuntimeException extends RuntimeException {
    public DisabledProductRuntimeException(String message) {
        super(message);
    }
}
