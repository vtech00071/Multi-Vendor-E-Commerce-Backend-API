package com.example.vendr.exceptions;

public class ProductDoesNotExistRuntimeException extends RuntimeException {
    public ProductDoesNotExistRuntimeException(String message) {
        super(message);
    }
}
