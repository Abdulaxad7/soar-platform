package com.example.handler.exceptions;

public class InsufficientProductsException extends RuntimeException{
    public InsufficientProductsException(String e) {
        super(e);
    }
}
