package com.campus.sports.model;

import java.io.Serializable;

/**
 * Phase 1: Core Application Setup and Design (CLO1)
 * Represents the User Entity with attributes, constructors, methods,
 * and comprehensive Java String validation logic.
 */
public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    private int userId;
    private String username;
    private String password;
    private String fullName;
    private String email;
    private String phone;
    private String department;
    private String role; // "STUDENT", "ATHLETE", "COACH", "ADMIN"
    private String registeredDate;

    // Default Constructor
    public User() {}

    // Parameterized Constructor
    public User(int userId, String username, String password, String fullName, 
                String email, String phone, String department, String role) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.department = department;
        this.role = role;
        this.registeredDate = java.time.LocalDate.now().toString();
    }

    // =========================================================================
    // PHASE 1: JAVA STRING VALIDATION LOGIC
    // =========================================================================

    /**
     * Validates username: must not be null/empty, length 3-20 characters, alphanumeric only.
     */
    public static boolean isValidUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        String clean = username.trim();
        return clean.length() >= 3 && clean.length() <= 20 && clean.matches("^[a-zA-Z0-9_]+$");
    }

    /**
     * Validates password: must be at least 6 characters, contains at least one letter and one number.
     */
    public static boolean isValidPassword(String password) {
        if (password == null || password.length() < 6) {
            return false;
        }
        boolean hasLetter = false;
        boolean hasDigit = false;
        for (char c : password.toCharArray()) {
            if (Character.isLetter(c)) hasLetter = true;
            if (Character.isDigit(c)) hasDigit = true;
        }
        return hasLetter && hasDigit;
    }

    /**
     * Validates email format using regex string manipulation.
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return email.trim().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    /**
     * Validates contact number (10 digits).
     */
    public static boolean isValidPhone(String phone) {
        if (phone == null) return false;
        String clean = phone.replaceAll("[^0-9]", "");
        return clean.length() >= 10 && clean.length() <= 12;
    }

    // Getters and Setters
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getRegisteredDate() { return registeredDate; }
    public void setRegisteredDate(String registeredDate) { this.registeredDate = registeredDate; }

    @Override
    public String toString() {
        return String.format("User[ID=%d, User='%s', Name='%s', Dept='%s', Role='%s']", 
                userId, username, fullName, department, role);
    }

    public String toJson() {
        return String.format("{\"userId\":%d,\"username\":\"%s\",\"fullName\":\"%s\",\"email\":\"%s\",\"phone\":\"%s\",\"department\":\"%s\",\"role\":\"%s\",\"registeredDate\":\"%s\"}",
                userId, escapeJson(username), escapeJson(fullName), escapeJson(email), 
                escapeJson(phone), escapeJson(department), escapeJson(role), registeredDate);
    }

    private String escapeJson(String s) {
        return s == null ? "" : s.replace("\"", "\\\"");
    }
}
