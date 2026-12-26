package com.example.vendr.exceptions;

public class InvalidUsernameOrUserDoestNotExist extends RuntimeException {
    public InvalidUsernameOrUserDoestNotExist(String message) {
        super(message);
    }
}
