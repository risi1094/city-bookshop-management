package util;

import model.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * FileHandler class demonstrating File I/O operations
 * Handles saving and loading data from files
 */
public class FileHandler {
    
    private static final String DATA_FOLDER = "data";
    private static final String USERS_FILE = DATA_FOLDER + "/users.dat";
    private static final String BOOKS_FILE = DATA_FOLDER + "/books.dat";
    private static final String CATEGORIES_FILE = DATA_FOLDER + "/categories.dat";
    
    // Initialize data folder
    static {
        File dataDir = new File(DATA_FOLDER);
        if (!dataDir.exists()) {
            dataDir.mkdirs();
        }
    }
    
    // ==================== USER OPERATIONS ====================
    
    /**
     * Save users to file
     */
    public static boolean saveUsers(List<User> users) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(USERS_FILE))) {
            oos.writeObject(users);
            return true;
        } catch (IOException e) {
            System.err.println("Error saving users: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Load users from file
     */
    @SuppressWarnings("unchecked")
    public static List<User> loadUsers() {
        File file = new File(USERS_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(USERS_FILE))) {
            return (List<User>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading users: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    // ==================== BOOK OPERATIONS ====================
    
    /**
     * Save books to file
     */
    public static boolean saveBooks(List<Book> books) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(BOOKS_FILE))) {
            oos.writeObject(books);
            return true;
        } catch (IOException e) {
            System.err.println("Error saving books: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Load books from file
     */
    @SuppressWarnings("unchecked")
    public static List<Book> loadBooks() {
        File file = new File(BOOKS_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(BOOKS_FILE))) {
            return (List<Book>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading books: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    // ==================== CATEGORY OPERATIONS ====================
    
    /**
     * Save categories to file
     */
    public static boolean saveCategories(List<Category> categories) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(CATEGORIES_FILE))) {
            oos.writeObject(categories);
            return true;
        } catch (IOException e) {
            System.err.println("Error saving categories: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Load categories from file
     */
    @SuppressWarnings("unchecked")
    public static List<Category> loadCategories() {
        File file = new File(CATEGORIES_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(CATEGORIES_FILE))) {
            return (List<Category>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading categories: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    // ==================== UTILITY METHODS ====================
    
    /**
     * Check if data files exist
     */
    public static boolean dataFilesExist() {
        return new File(USERS_FILE).exists() && 
               new File(BOOKS_FILE).exists() && 
               new File(CATEGORIES_FILE).exists();
    }
    
    /**
     * Initialize default data
     */
    public static void initializeDefaultData() {
        // Create default manager account
        List<User> users = new ArrayList<>();
        Manager defaultManager = new Manager("M001", "admin", "admin123", "System Administrator", "admin@citybookshop.com", "Management");
        users.add(defaultManager);
        
        // Create a default cashier
        Cashier defaultCashier = new Cashier("C001", "cashier", "cash123", "John Doe", "cashier@citybookshop.com", "Morning");
        users.add(defaultCashier);
        
        saveUsers(users);
        
        // Create default categories
        List<Category> categories = new ArrayList<>();
        categories.add(new Category("CAT001", "Fiction", "Fictional books and novels"));
        categories.add(new Category("CAT002", "Non-Fiction", "Non-fictional books"));
        categories.add(new Category("CAT003", "Science", "Science and technology books"));
        categories.add(new Category("CAT004", "History", "Historical books"));
        categories.add(new Category("CAT005", "Biography", "Biographies and memoirs"));
        categories.add(new Category("CAT006", "Children", "Children's books"));
        
        saveCategories(categories);
        
        // Create default books
        List<Book> books = new ArrayList<>();
        books.add(new Book("B001", "The Great Gatsby", "F. Scott Fitzgerald", "9780743273565", "Fiction", 15.99, 25, "Scribner", 1925, "A classic American novel"));
        books.add(new Book("B002", "To Kill a Mockingbird", "Harper Lee", "9780061120084", "Fiction", 18.99, 30, "Harper Perennial", 1960, "A gripping tale of racial injustice"));
        books.add(new Book("B003", "1984", "George Orwell", "9780451524935", "Fiction", 16.99, 20, "Signet Classic", 1949, "Dystopian social science fiction"));
        books.add(new Book("B004", "Sapiens", "Yuval Noah Harari", "9780062316097", "Non-Fiction", 24.99, 15, "Harper", 2015, "A brief history of humankind"));
        books.add(new Book("B005", "A Brief History of Time", "Stephen Hawking", "9780553380163", "Science", 19.99, 18, "Bantam", 1988, "From the Big Bang to Black Holes"));
        
        saveBooks(books);
        
        System.out.println("Default data initialized successfully!");
    }
}
