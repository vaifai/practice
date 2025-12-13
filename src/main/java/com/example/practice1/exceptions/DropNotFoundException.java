package com.example.practice1.exceptions;

public class DropNotFoundException extends RuntimeException {
    public DropNotFoundException(String message) {
        super(message);
    }
}
