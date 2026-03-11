package model;

import java.io.Serializable;
import java.util.regex.Pattern;

/**
 * Abstract User class demonstrating Abstraction, Encapsulation, and Inheritance.
 * Base class for all user types in the bookshop management system.
 *
 * <p>This class provides core user functionality and enforces data validation:
 * <ul>
 *   <li>All user fields are encapsulated with private access</li>
 *   <li>Username must be alphanumeric and at least 3 characters</li>
 *   <li>Password must be at least 6 characters</li>
 *   <li>Email must follow a valid format (basic validation)</li>
 *   <li>Required fields cannot be null or empty</li>
 * </ul>
 *
 * <p>Subclasses must implement:
 * <ul>
 *   <li>{@link #displayRole()} - to display the specific role information</li>
 *   <li>{@link #hasPermission(String)} - to define role-based permissions</li>
 * </ul>
 *
 * @author City Bookshop Development Team
 * @version 2.0
 * @see Manager
 * @see Cashier
 */
public abstract class User implements Serializable {
    private static final long serialVersionUID = 1L;

    // Email validation pattern (basic format)
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );

    // Encapsulation: Private fields
    private String userId;
    private String username;
    private String password;
    private String fullName;
    private String email;
    private String userType;

    /**
     * Constructs a new User with validation.
     *
     * @param userId   unique identifier for the user (cannot be null or empty)
     * @param username login username (must be alphanumeric, at least 3 characters)
     * @param password user password (must be at least 6 characters)
     * @param fullName full name of the user (cannot be null or empty)
     * @param email    email address (must be valid format)
     * @param userType type of user (MANAGER or CASHIER)
     * @throws IllegalArgumentException if any validation fails
     */
    public User(String userId, String username, String password, String fullName, String email, String userType) {
        validateUserId(userId);
        validateUsername(username);
        validatePassword(password);
        validateFullName(fullName);
        validateEmail(email);
        validateUserType(userType);

        this.userId = userId;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.email = email;
        this.userType = userType;
    }

    // ==================== VALIDATION METHODS ====================

    /**
     * Validates the user ID is not null or empty.
     *
     * @param userId the user ID to validate
     * @throws IllegalArgumentException if userId is null or empty
     */
    private void validateUserId(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be null or empty");
        }
    }

    /**
     * Validates the username meets requirements.
     * Username must be at least 3 characters and contain only alphanumeric characters or underscores.
     *
     * @param username the username to validate
     * @throws IllegalArgumentException if username is invalid
     */
    private void validateUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be null or empty");
        }
        if (username.length() < 3) {
            throw new IllegalArgumentException("Username must be at least 3 characters long");
        }
        if (!username.matches("^[a-zA-Z0-9_]+$")) {
            throw new IllegalArgumentException("Username can only contain letters, numbers, and underscores");
        }
    }

    /**
     * Validates the password meets security requirements.
     * Password must be at least 6 characters long.
     *
     * @param password the password to validate
     * @throws IllegalArgumentException if password is invalid
     */
    private void validatePassword(String password) {
        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Password cannot be null or empty");
        }
        if (password.length() < 6) {
            throw new IllegalArgumentException("Password must be at least 6 characters long");
        }
    }

    /**
     * Validates the full name is not null or empty.
     *
     * @param fullName the full name to validate
     * @throws IllegalArgumentException if fullName is invalid
     */
    private void validateFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("Full name cannot be null or empty");
        }
    }

    /**
     * Validates the email address format.
     *
     * @param email the email to validate
     * @throws IllegalArgumentException if email format is invalid
     */
    private void validateEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException("Invalid email format: " + email);
        }
    }

    /**
     * Validates the user type is recognized.
     *
     * @param userType the user type to validate
     * @throws IllegalArgumentException if userType is not MANAGER or CASHIER
     */
    private void validateUserType(String userType) {
        if (userType == null || userType.trim().isEmpty()) {
            throw new IllegalArgumentException("User type cannot be null or empty");
        }
        if (!userType.equals("MANAGER") && !userType.equals("CASHIER")) {
            throw new IllegalArgumentException("User type must be either MANAGER or CASHIER");
        }
    }

    // ==================== GETTERS AND SETTERS (ENCAPSULATION) ====================

    /**
     * Gets the unique user ID.
     *
     * @return the user ID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * Sets the user ID with validation.
     *
     * @param userId the new user ID (cannot be null or empty)
     * @throws IllegalArgumentException if userId is invalid
     */
    public void setUserId(String userId) {
        validateUserId(userId);
        this.userId = userId;
    }

    /**
     * Gets the username.
     *
     * @return the username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Sets the username with validation.
     *
     * @param username the new username (must be at least 3 alphanumeric characters)
     * @throws IllegalArgumentException if username is invalid
     */
    public void setUsername(String username) {
        validateUsername(username);
        this.username = username;
    }

    /**
     * Gets the password.
     *
     * @return the password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets the password with validation.
     *
     * @param password the new password (must be at least 6 characters)
     * @throws IllegalArgumentException if password is invalid
     */
    public void setPassword(String password) {
        validatePassword(password);
        this.password = password;
    }

    /**
     * Gets the full name of the user.
     *
     * @return the full name
     */
    public String getFullName() {
        return fullName;
    }

    /**
     * Sets the full name with validation.
     *
     * @param fullName the new full name (cannot be null or empty)
     * @throws IllegalArgumentException if fullName is invalid
     */
    public void setFullName(String fullName) {
        validateFullName(fullName);
        this.fullName = fullName;
    }

    /**
     * Gets the email address.
     *
     * @return the email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email address with validation.
     *
     * @param email the new email (must be valid format)
     * @throws IllegalArgumentException if email format is invalid
     */
    public void setEmail(String email) {
        validateEmail(email);
        this.email = email;
    }

    /**
     * Gets the user type (MANAGER or CASHIER).
     *
     * @return the user type
     */
    public String getUserType() {
        return userType;
    }

    /**
     * Sets the user type with validation.
     *
     * @param userType the new user type (must be MANAGER or CASHIER)
     * @throws IllegalArgumentException if userType is invalid
     */
    public void setUserType(String userType) {
        validateUserType(userType);
        this.userType = userType;
    }

    // ==================== ABSTRACT METHODS (ABSTRACTION) ====================

    /**
     * Displays role-specific information.
     * This method must be implemented by subclasses to provide role-specific display logic.
     *
     * <p>Demonstrates Polymorphism - each subclass provides its own implementation.
     */
    public abstract void displayRole();

    /**
     * Checks if the user has a specific permission.
     * This method must be implemented by subclasses to define role-based access control.
     *
     * <p>Demonstrates Polymorphism - permission logic varies by user type.
     *
     * @param permission the permission to check (e.g., "add_books", "view_books")
     * @return true if the user has the permission, false otherwise
     */
    public abstract boolean hasPermission(String permission);

    /**
     * Returns a string representation of the User object.
     *
     * @return formatted string with user details (password excluded for security)
     */
    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", username='" + username + '\'' +
                ", fullName='" + fullName + '\'' +
                ", userType='" + userType + '\'' +
                '}';
    }
}
