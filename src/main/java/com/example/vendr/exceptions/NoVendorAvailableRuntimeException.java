package com.example.vendr.exceptions;

public class NoVendorAvailableRuntimeException extends RuntimeException {
    public NoVendorAvailableRuntimeException(String message) {
        super(message);
    }
}
