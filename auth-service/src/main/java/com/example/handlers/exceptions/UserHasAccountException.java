package com.example.handlers.exceptions;

public class UserHasAccountException extends RuntimeException {
    public UserHasAccountException(String s) {
        super(s);
    }
}
