package com.example.handlers.exceptions;

public class TokenExpiredException extends RuntimeException {
    public TokenExpiredException(String invalidAccessToken) {
        super(invalidAccessToken);
    }
}
