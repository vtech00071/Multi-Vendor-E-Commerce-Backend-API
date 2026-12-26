package com.example.vendr.exceptions;

public class StoreDoesNotExist extends RuntimeException{
    public StoreDoesNotExist(String message) {
        super(message);
    }
}
