package com.campus.sports.controller;

import com.campus.sports.exception.InvalidCredentialsException;
import com.campus.sports.exception.UserAlreadyExistsException;
import com.campus.sports.exception.ValidationException;
import com.campus.sports.model.User;
import com.campus.sports.server.HttpSessionManager;
import com.campus.sports.server.HttpSessionManager.HttpSession;
import com.campus.sports.service.UserService;

import java.util.Map;

/**
 * Phase 4: Server-Side Integration and Execution (CLO1, CLO2, CLO3)
 * Processes User Registration and Login requests using Servlets,
 * validates user credentials on server-side, and establishes HttpSessions.
 */
public class AuthServlet {

    private final UserService userService;

    public AuthServlet(UserService userService) {
        this.userService = userService;
    }

    /**
     * Handles Login Request (POST /login)
     * Validates credentials, sets up HttpSession with currentUser attribute.
     */
    public String processLogin(Map<String, String> params, String[] outSessionId) {
        String username = params.get("username");
        String password = params.get("password");

        try {
            User authenticatedUser = userService.authenticate(username, password);
            
            // Phase 4: Session Tracking using HttpSession
            HttpSession session = HttpSessionManager.createSession();
            session.setAttribute("currentUser", authenticatedUser);
            session.setAttribute("userRole", authenticatedUser.getRole());
            
            if (outSessionId != null && outSessionId.length > 0) {
                outSessionId[0] = session.getId();
            }

            return String.format(
                "{\"success\":true,\"message\":\"Login successful! Welcome back %s.\",\"sessionId\":\"%s\",\"user\":%s}",
                authenticatedUser.getFullName(), session.getId(), authenticatedUser.toJson()
            );

        } catch (InvalidCredentialsException e) {
            return String.format("{\"success\":false,\"message\":\"%s\"}", e.getMessage());
        } catch (Exception e) {
            return "{\"success\":false,\"message\":\"Server Error during authentication: " + e.getMessage() + "\"}";
        }
    }

    /**
     * Handles Registration Request (POST /register)
     * Performs server-side validation and persists user.
     */
    public String processRegistration(Map<String, String> params) {
        String username = params.get("username");
        String password = params.get("password");
        String fullName = params.get("fullName");
        String email = params.get("email");
        String phone = params.get("phone");
        String department = params.getOrDefault("department", "MCA");
        String role = params.getOrDefault("role", "ATHLETE");

        User newUser = new User(0, username, password, fullName, email, phone, department, role);

        try {
            User registered = userService.register(newUser);
            return String.format(
                "{\"success\":true,\"message\":\"Registration successful! Please login with your credentials.\",\"user\":%s}",
                registered.toJson()
            );
        } catch (ValidationException | UserAlreadyExistsException e) {
            return String.format("{\"success\":false,\"message\":\"%s\"}", e.getMessage());
        } catch (Exception e) {
            return "{\"success\":false,\"message\":\"Unexpected server error: " + e.getMessage() + "\"}";
        }
    }
}
