package com.example.handlers.exceptions;

public class UsernameGenerateException extends RuntimeException {
    public UsernameGenerateException(String couldNotSetGeneratedUsername, IllegalAccessException e) {
        super(couldNotSetGeneratedUsername, e);
    }
}
