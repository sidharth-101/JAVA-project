package com.campus.sports.exception;

/**
 * Phase 2: Structured Programming and Reliability (CLO2)
 * Thrown when trying to register a username or email that already exists.
 */
public class UserAlreadyExistsException extends Exception {
    private static final long serialVersionUID = 1L;

    public UserAlreadyExistsException(String message) {
        super(message);
    }
}
