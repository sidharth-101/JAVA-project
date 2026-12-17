package com.campus.sports.service;

import com.campus.sports.exception.InvalidCredentialsException;
import com.campus.sports.exception.UserAlreadyExistsException;
import com.campus.sports.exception.ValidationException;
import com.campus.sports.model.User;

import java.util.List;

/**
 * Phase 2: Structured Programming and Reliability (CLO2)
 * Interface for User Operations (Registration, Authentication, and Validation).
 */
public interface UserService {

    /**
     * Registers a new user after comprehensive validation.
     * @throws ValidationException if any input violates format rules.
     * @throws UserAlreadyExistsException if username or email is already taken.
     */
    User register(User user) throws ValidationException, UserAlreadyExistsException;

    /**
     * Authenticates a user with username and password.
     * @throws InvalidCredentialsException if authentication fails.
     */
    User authenticate(String username, String password) throws InvalidCredentialsException;

    /**
     * Validates user entity attributes.
     */
    void validateUser(User user) throws ValidationException;

    /**
     * Finds a user by ID.
     */
    User getUserById(int userId);

    /**
     * Returns all registered users.
     */
    List<User> getAllUsers();
}
