package com.example.vendr.exceptions;

public class NoVendorNearByRuntimeException extends RuntimeException {
    public NoVendorNearByRuntimeException(String message) {
        super(message);
    }
}
