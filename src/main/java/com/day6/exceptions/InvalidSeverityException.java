package com.day6.exceptions;

public class InvalidSeverityException extends RuntimeException {
    public InvalidSeverityException(String message) {
        super(message);
    }
}
