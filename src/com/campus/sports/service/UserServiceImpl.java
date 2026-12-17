package com.campus.sports.service;

import com.campus.sports.exception.InvalidCredentialsException;
import com.campus.sports.exception.UserAlreadyExistsException;
import com.campus.sports.exception.ValidationException;
import com.campus.sports.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Phase 2: Implementation of UserService with robust exception handling and validation.
 */
public class UserServiceImpl implements UserService {

    private final Map<String, User> userDatabase = new ConcurrentHashMap<>();
    private final AtomicInteger idGenerator = new AtomicInteger(100);

    public UserServiceImpl() {
        seedInitialUsers();
    }

    private void seedInitialUsers() {
        // Pre-seeded users for demo in front of teacher
        User admin = new User(idGenerator.incrementAndGet(), "admin", "admin123", "Prof. Rajesh Kumar", 
                              "rajesh.kumar@campus.edu", "9876543210", "Physical Education", "ADMIN");
        User coach = new User(idGenerator.incrementAndGet(), "coach_vikram", "coach2026", "Vikram Rathore", 
                              "vikram.coach@campus.edu", "9876543211", "Sports Council", "COACH");
        User athlete = new User(idGenerator.incrementAndGet(), "sidharth38", "pass123", "Sidharth P", 
                                "sidharth.mca@campus.edu", "9876543212", "MCA", "ATHLETE");
        User student = new User(idGenerator.incrementAndGet(), "ananya_s", "student1", "Ananya Sharma", 
                                "ananya.sharma@campus.edu", "9876543213", "B.Tech CSE", "STUDENT");

        userDatabase.put(admin.getUsername().toLowerCase(), admin);
        userDatabase.put(coach.getUsername().toLowerCase(), coach);
        userDatabase.put(athlete.getUsername().toLowerCase(), athlete);
        userDatabase.put(student.getUsername().toLowerCase(), student);
    }

    @Override
    public User register(User user) throws ValidationException, UserAlreadyExistsException {
        // 1. Validate inputs using Java string handling
        validateUser(user);

        // 2. Check duplicate username or email
        String usernameKey = user.getUsername().trim().toLowerCase();
        if (userDatabase.containsKey(usernameKey)) {
            throw new UserAlreadyExistsException("Username '" + user.getUsername() + "' is already registered! Please choose another.");
        }

        for (User existing : userDatabase.values()) {
            if (existing.getEmail().equalsIgnoreCase(user.getEmail().trim())) {
                throw new UserAlreadyExistsException("Email address '" + user.getEmail() + "' is already linked to an existing account!");
            }
        }

        // 3. Assign ID and save
        user.setUserId(idGenerator.incrementAndGet());
        user.setUsername(user.getUsername().trim());
        userDatabase.put(usernameKey, user);
        return user;
    }

    @Override
    public User authenticate(String username, String password) throws InvalidCredentialsException {
        if (username == null || username.trim().isEmpty() || password == null || password.isEmpty()) {
            throw new InvalidCredentialsException("Username and Password are required fields!");
        }

        String key = username.trim().toLowerCase();
        User user = userDatabase.get(key);

        if (user == null || !user.getPassword().equals(password)) {
            throw new InvalidCredentialsException("Invalid username or password! Please check your credentials.");
        }

        return user;
    }

    @Override
    public void validateUser(User user) throws ValidationException {
        if (user == null) {
            throw new ValidationException("User profile data cannot be null!");
        }

        if (!User.isValidUsername(user.getUsername())) {
            throw new ValidationException("Invalid Username: Must be 3-20 characters long and contain only letters, numbers, or underscores.");
        }

        if (!User.isValidPassword(user.getPassword())) {
            throw new ValidationException("Invalid Password: Must be at least 6 characters and contain both letters and digits.");
        }

        if (!User.isValidEmail(user.getEmail())) {
            throw new ValidationException("Invalid Email format: Please provide a valid institutional email address.");
        }

        if (user.getFullName() == null || user.getFullName().trim().length() < 2) {
            throw new ValidationException("Full Name must contain at least 2 characters.");
        }

        if (!User.isValidPhone(user.getPhone())) {
            throw new ValidationException("Phone number must contain at least 10 valid numerical digits.");
        }
    }

    @Override
    public User getUserById(int userId) {
        for (User u : userDatabase.values()) {
            if (u.getUserId() == userId) return u;
        }
        return null;
    }

    @Override
    public List<User> getAllUsers() {
        return new ArrayList<>(userDatabase.values());
    }
}
