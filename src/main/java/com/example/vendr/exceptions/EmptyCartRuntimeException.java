package com.example.vendr.exceptions;

public class EmptyCartRuntimeException extends RuntimeException {
    public EmptyCartRuntimeException(String message) {
        super(message);
    }
}
