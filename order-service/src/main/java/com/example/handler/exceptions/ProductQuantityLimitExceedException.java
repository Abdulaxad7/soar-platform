package com.example.handler.exceptions;

public class ProductQuantityLimitExceedException extends RuntimeException {
    public ProductQuantityLimitExceedException(String format) {
        super(format);
    }
}
