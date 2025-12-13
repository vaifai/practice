package com.example.practice1.exceptions;

public class InventoryExhaustedException extends RuntimeException {
    public InventoryExhaustedException(String message) {
        super(message);
    }
}
