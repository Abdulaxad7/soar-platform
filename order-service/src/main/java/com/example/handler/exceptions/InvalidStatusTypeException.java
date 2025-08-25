package com.example.handler.exceptions;

public class InvalidStatusTypeException extends RuntimeException {
    public InvalidStatusTypeException(String message) {
        super(message);
    }
}
