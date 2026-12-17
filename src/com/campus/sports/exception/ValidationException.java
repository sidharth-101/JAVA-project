package com.campus.sports.exception;

/**
 * Phase 2: Structured Programming and Reliability (CLO2)
 * Thrown when user input fails business validation checks.
 */
public class ValidationException extends Exception {
    private static final long serialVersionUID = 1L;

    public ValidationException(String message) {
        super(message);
    }
}
