package com.example.handler.exceptions;

public class InventoryServiceIsUnavailableException extends RuntimeException{
    public InventoryServiceIsUnavailableException(String e) {
        super(e);
    }
}
