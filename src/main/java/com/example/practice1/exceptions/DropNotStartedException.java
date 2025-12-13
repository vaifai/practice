package com.example.practice1.exceptions;

public class DropNotStartedException extends RuntimeException {
    public DropNotStartedException(String message) {
        super(message);
    }
}
