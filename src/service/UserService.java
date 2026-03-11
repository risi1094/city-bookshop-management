package service;

import model.*;
import util.FileHandler;
import java.util.ArrayList;
import java.util.List;

/**
 * UserService class for managing user authentication and operations.
 * Handles all user-related business logic with proper error handling and access control.
 *
 * <p>This service provides:
 * <ul>
 *   <li><b>Authentication</b>: Secure user login validation</li>
 *   <li><b>Error Handling</b>: Try-catch blocks for all critical operations</li>
 *   <li><b>Role-Based Access Control</b>: Permission checks for user management</li>
 *   <li><b>Data Validation</b>: Input validation before processing</li>
 * </ul>
 *
 * @author City Bookshop Development Team
 * @version 2.0
 */
public class UserService {

    private List<User> users;

    /**
     * Constructs a new UserService and loads existing users from storage.
     * Initializes default data if no users exist.
     */
    public UserService() {
        try {
            this.users = FileHandler.loadUsers();

            // Initialize default data if no users exist
            if (users.isEmpty()) {
                System.out.println("No users found. Initializing default data...");
                FileHandler.initializeDefaultData();
                this.users = FileHandler.loadUsers();
            }

            System.out.println("Users loaded successfully. Total: " + users.size());
        } catch (Exception e) {
            System.err.println("Error loading users: " + e.getMessage());
            this.users = new ArrayList<>();
        }
    }

    /**
     * Authenticates a user with username and password.
     * Handles login attempts with proper validation and error handling.
     *
     * @param username the username to authenticate (cannot be null or empty)
     * @param password the password to verify (cannot be null or empty)
     * @return the authenticated User object if successful, null otherwise
     * @throws IllegalArgumentException if username or password is null or empty
     */
    public User authenticate(String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be null or empty");
        }
        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Password cannot be null or empty");
        }

        try {
            User user = users.stream()
                    .filter(u -> u.getUsername().equals(username) &&
                               u.getPassword().equals(password))
                    .findFirst()
                    .orElse(null);

            if (user != null) {
                System.out.println("Authentication successful for user: " + username);
            } else {
                System.err.println("Authentication failed for user: " + username);
            }

            return user;
        } catch (Exception e) {
            System.err.println("Error during authentication: " + e.getMessage());
            return null;
        }
    }

    /**
     * Gets all users in the system.
     * Returns a defensive copy to prevent external modification.
     *
     * @return list of all users (defensive copy)
     */
    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }

    /**
     * Adds a new user to the system.
     * This is a Manager-only operation that requires proper permissions.
     *
     * <p><b>Role-Based Access Control</b>: Only users with "create_account" permission can execute this.
     *
     * @param user           the user to add (cannot be null)
     * @param currentUser    the user performing the operation (must have create_account permission)
     * @return true if user was added successfully, false otherwise
     * @throws IllegalArgumentException if user is null or username already exists
     * @throws SecurityException       if currentUser lacks permission
     */
    public boolean addUser(User user, User currentUser) {
        // Input validation
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }
        if (currentUser == null) {
            throw new IllegalArgumentException("Current user cannot be null");
        }

        // Role-based access control
        if (!currentUser.hasPermission("create_account")) {
            throw new SecurityException("User does not have permission to create accounts. Manager access required.");
        }

        try {
            // Check if username already exists
            if (findUserByUsername(user.getUsername()) != null) {
                System.err.println("Username already exists: " + user.getUsername());
                return false;
            }

            users.add(user);
            boolean saved = FileHandler.saveUsers(users);

            if (saved) {
                System.out.println("User added successfully: " + user.getUsername());
            } else {
                System.err.println("Failed to save user to storage");
            }

            return saved;
        } catch (Exception e) {
            System.err.println("Error adding user: " + e.getMessage());
            return false;
        }
    }

    /**
     * Updates an existing user's information.
     * This is a Manager-only operation that requires proper permissions.
     *
     * <p><b>Role-Based Access Control</b>: Only users with "manage_users" permission can execute this.
     *
     * @param updatedUser the user with updated information (cannot be null)
     * @param currentUser the user performing the operation (must have manage_users permission)
     * @return true if user was updated successfully, false otherwise
     * @throws IllegalArgumentException if updatedUser or currentUser is null
     * @throws SecurityException       if currentUser lacks permission
     */
    public boolean updateUser(User updatedUser, User currentUser) {
        if (updatedUser == null) {
            throw new IllegalArgumentException("Updated user cannot be null");
        }
        if (currentUser == null) {
            throw new IllegalArgumentException("Current user cannot be null");
        }

        // Role-based access control
        if (!currentUser.hasPermission("manage_users")) {
            throw new SecurityException("User does not have permission to manage users. Manager access required.");
        }

        try {
            for (int i = 0; i < users.size(); i++) {
                if (users.get(i).getUserId().equals(updatedUser.getUserId())) {
                    users.set(i, updatedUser);
                    boolean saved = FileHandler.saveUsers(users);

                    if (saved) {
                        System.out.println("User updated successfully: " + updatedUser.getUsername());
                    } else {
                        System.err.println("Failed to save updated user to storage");
                    }

                    return saved;
                }
            }

            System.err.println("User not found: " + updatedUser.getUserId());
            return false;
        } catch (Exception e) {
            System.err.println("Error updating user: " + e.getMessage());
            return false;
        }
    }

    /**
     * Deletes a user from the system.
     * This is a Manager-only operation that requires proper permissions.
     *
     * <p><b>Role-Based Access Control</b>: Only users with "manage_users" permission can execute this.
     * <p><b>Safety Check</b>: The default admin user cannot be deleted to maintain system access.
     *
     * @param userId      the ID of the user to delete (cannot be null or empty)
     * @param currentUser the user performing the operation (must have manage_users permission)
     * @return true if user was deleted successfully, false otherwise
     * @throws IllegalArgumentException if userId is invalid or attempting to delete admin user
     * @throws SecurityException       if currentUser lacks permission
     */
    public boolean deleteUser(String userId, User currentUser) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be null or empty");
        }
        if (currentUser == null) {
            throw new IllegalArgumentException("Current user cannot be null");
        }

        // Role-based access control
        if (!currentUser.hasPermission("manage_users")) {
            throw new SecurityException("User does not have permission to manage users. Manager access required.");
        }

        try {
            User user = findUserById(userId);
            if (user != null) {
                // Safety check: Prevent deleting the admin user
                if ("admin".equalsIgnoreCase(user.getUsername())) {
                    throw new IllegalArgumentException("Cannot delete the default admin user. This user is required for system access.");
                }

                users.remove(user);
                boolean saved = FileHandler.saveUsers(users);

                if (saved) {
                    System.out.println("User deleted successfully: " + user.getUsername());
                } else {
                    System.err.println("Failed to save changes to storage");
                }

                return saved;
            }

            System.err.println("User not found: " + userId);
            return false;
        } catch (Exception e) {
            System.err.println("Error deleting user: " + e.getMessage());
            return false;
        }
    }

    /**
     * Finds a user by their unique ID.
     *
     * @param userId the user ID to search for (cannot be null or empty)
     * @return the user if found, null otherwise
     * @throws IllegalArgumentException if userId is null or empty
     */
    public User findUserById(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be null or empty");
        }

        try {
            return users.stream()
                    .filter(user -> user.getUserId().equalsIgnoreCase(userId))
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            System.err.println("Error finding user by ID: " + e.getMessage());
            return null;
        }
    }

    /**
     * Finds a user by their username.
     *
     * @param username the username to search for (cannot be null or empty)
     * @return the user if found, null otherwise
     * @throws IllegalArgumentException if username is null or empty
     */
    public User findUserByUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be null or empty");
        }

        try {
            return users.stream()
                    .filter(user -> user.getUsername().equalsIgnoreCase(username))
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            System.err.println("Error finding user by username: " + e.getMessage());
            return null;
        }
    }

    /**
     * Generates the next available user ID based on user type.
     *
     * @param userType the type of user ("MANAGER" or "CASHIER")
     * @return next user ID in format "M###" for managers or "C###" for cashiers
     * @throws IllegalArgumentException if userType is invalid
     */
    public String getNextUserId(String userType) {
        if (userType == null || userType.trim().isEmpty()) {
            throw new IllegalArgumentException("User type cannot be null or empty");
        }
        if (!userType.equals("MANAGER") && !userType.equals("CASHIER")) {
            throw new IllegalArgumentException("User type must be either MANAGER or CASHIER");
        }

        try {
            String prefix = userType.equals("MANAGER") ? "M" : "C";
            int maxId = users.stream()
                    .filter(user -> user.getUserType().equals(userType))
                    .map(User::getUserId)
                    .filter(id -> id.startsWith(prefix))
                    .map(id -> id.substring(1))
                    .filter(id -> id.matches("\\d+"))
                    .mapToInt(Integer::parseInt)
                    .max()
                    .orElse(0);
            return String.format("%s%03d", prefix, maxId + 1);
        } catch (Exception e) {
            System.err.println("Error generating next user ID: " + e.getMessage());
            return userType.equals("MANAGER") ? "M001" : "C001";
        }
    }

    /**
     * Gets all cashiers in the system.
     *
     * @return list of cashier users
     */
    public List<User> getCashiers() {
        try {
            List<User> cashiers = new ArrayList<>();
            for (User user : users) {
                if (user instanceof Cashier) {
                    cashiers.add(user);
                }
            }
            return cashiers;
        } catch (Exception e) {
            System.err.println("Error getting cashiers: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Gets all managers in the system.
     *
     * @return list of manager users
     */
    public List<User> getManagers() {
        try {
            List<User> managers = new ArrayList<>();
            for (User user : users) {
                if (user instanceof Manager) {
                    managers.add(user);
                }
            }
            return managers;
        } catch (Exception e) {
            System.err.println("Error getting managers: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Reloads all users from storage.
     * Useful after external modifications to the data files.
     */
    public void reloadUsers() {
        try {
            this.users = FileHandler.loadUsers();
            System.out.println("Users reloaded successfully. Total: " + users.size());
        } catch (Exception e) {
            System.err.println("Error reloading users: " + e.getMessage());
        }
    }

    // ==================== BACKWARD COMPATIBILITY METHODS ====================
    // These methods are provided for backward compatibility with existing UI code.
    // For production use with RBAC, use the versions that accept a User parameter.

    /**
     * Adds a user without permission check (backward compatibility).
     * <p><b>WARNING</b>: This method bypasses role-based access control.
     * Use {@link #addUser(User, User)} for proper RBAC.
     *
     * @param user the user to add
     * @return true if successful, false otherwise
     * @deprecated Use {@link #addUser(User, User)} for proper access control
     */
    @Deprecated
    public boolean addUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }

        try {
            // Check if username already exists
            if (findUserByUsername(user.getUsername()) != null) {
                System.err.println("Username already exists: " + user.getUsername());
                return false;
            }

            users.add(user);
            boolean saved = FileHandler.saveUsers(users);

            if (saved) {
                System.out.println("User added successfully: " + user.getUsername());
            } else {
                System.err.println("Failed to save user to storage");
            }

            return saved;
        } catch (Exception e) {
            System.err.println("Error adding user: " + e.getMessage());
            return false;
        }
    }
}
