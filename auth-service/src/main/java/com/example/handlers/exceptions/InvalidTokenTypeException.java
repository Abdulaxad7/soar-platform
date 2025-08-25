package com.example.handlers.exceptions;

public class InvalidTokenTypeException extends RuntimeException {
    public InvalidTokenTypeException(String invalidRefreshTokenType) {
        super(invalidRefreshTokenType);
    }
}
