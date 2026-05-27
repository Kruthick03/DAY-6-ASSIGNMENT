package com.day6minibugtracker.exceptions;

public class InvalidSeverityException extends RuntimeException {
    public InvalidSeverityException(String message) {
        super(message);
    }
}
