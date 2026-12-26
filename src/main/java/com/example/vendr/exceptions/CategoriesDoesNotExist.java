package com.example.vendr.exceptions;

public class CategoriesDoesNotExist extends RuntimeException {
    public CategoriesDoesNotExist(String message) {
        super(message);
    }
}
