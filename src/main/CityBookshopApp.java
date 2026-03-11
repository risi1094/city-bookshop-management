package main;

import ui.LoginWindow;
import ui.theme.PremiumTheme;
import util.FileHandler;
import javax.swing.SwingUtilities;

/**
 * Main Application Class for City Bookshop Management System
 * 
 * This system demonstrates Object-Oriented Programming concepts:
 * 
 * 1. ENCAPSULATION: All classes use private fields with public getters/setters
 *    - Book, User, Category classes encapsulate their data
 * 
 * 2. INHERITANCE: User hierarchy demonstrates inheritance
 *    - User (abstract base class)
 *    - Cashier extends User
 *    - Manager extends User
 * 
 * 3. ABSTRACTION: Abstract User class with abstract methods
 *    - displayRole() and hasPermission() are abstract
 * 
 * 4. POLYMORPHISM: Same method behaves differently based on object type
 *    - hasPermission() works differently for Cashier vs Manager
 *    - displayRole() shows different messages for each user type
 * 
 * 5. FILE I/O: Data persistence using serialization
 *    - FileHandler class manages reading/writing to files
 * 
 * 6. SERVICE LAYER: Business logic separation
 *    - BookService, UserService, CategoryService
 */
public class CityBookshopApp {
    
    public static void main(String[] args) {
        // Initialize data files if they don't exist
        if (!FileHandler.dataFilesExist()) {
            System.out.println("Initializing system with default data...");
            FileHandler.initializeDefaultData();
            System.out.println("System initialized successfully!");
        }
        
        // Launch Swing application on Event Dispatch Thread
        PremiumTheme.apply();
        SwingUtilities.invokeLater(() -> {
            new LoginWindow();
        });
    }
}
