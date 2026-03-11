# City Bookshop Management System - OOP Concepts Documentation

## Object-Oriented Programming Concepts Applied

This document explains the OOP concepts implemented in the City Bookshop Management System.

---

## 1. ENCAPSULATION

Encapsulation is the bundling of data and methods that operate on that data within a single unit (class), restricting direct access to some components.

### Implementation in the System:

#### Example 1: Book Class
```java
public class Book implements Serializable {
    // Private fields - Data hiding
    private String bookId;
    private String title;
    private String author;
    private double price;
    private int stockQuantity;
    
    // Public getters - Controlled read access
    public String getTitle() {
        return title;
    }
    
    public double getPrice() {
        return price;
    }
    
    // Public setters - Controlled write access with validation
    public void setPrice(double price) {
        this.price = price;
    }
    
    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }
    
    // Business logic methods
    public boolean isInStock() {
        return stockQuantity > 0;
    }
    
    public boolean decreaseStock(int quantity) {
        if (this.stockQuantity >= quantity) {
            this.stockQuantity -= quantity;
            return true;
        }
        return false;
    }
}
```

**Benefits:**
- Data protection: Direct access to fields is prevented
- Validation: Setters can include validation logic
- Flexibility: Internal implementation can change without affecting external code
- Maintainability: Easier to modify and debug

#### Example 2: User Class
```java
public abstract class User implements Serializable {
    // Private fields
    private String userId;
    private String username;
    private String password;
    private String fullName;
    
    // Public getters and setters for controlled access
    public String getUsername() {
        return username;
    }
    
    public void setPassword(String password) {
        this.password = password; // Could add encryption here
    }
}
```

---

## 2. INHERITANCE

Inheritance allows a class to inherit properties and methods from another class, promoting code reuse.

### Implementation in the System:

#### Class Hierarchy:
```
User (Abstract Base Class)
  ├── Cashier (extends User)
  └── Manager (extends User)
```

#### Example: User Hierarchy

**Parent Class (User.java):**
```java
public abstract class User implements Serializable {
    // Common attributes for all users
    private String userId;
    private String username;
    private String password;
    private String fullName;
    private String email;
    private String userType;
    
    // Constructor
    public User(String userId, String username, String password, 
                String fullName, String email, String userType) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.email = email;
        this.userType = userType;
    }
    
    // Abstract methods - must be implemented by child classes
    public abstract void displayRole();
    public abstract boolean hasPermission(String permission);
}
```

**Child Class 1 (Cashier.java):**
```java
public class Cashier extends User {
    // Cashier-specific attributes
    private String shiftTime;
    private double salesCount;
    
    // Constructor calls parent constructor
    public Cashier(String userId, String username, String password, 
                   String fullName, String email) {
        super(userId, username, password, fullName, email, "CASHIER");
        this.shiftTime = "";
        this.salesCount = 0.0;
    }
    
    // Cashier-specific methods
    public void viewBookDetails() {
        System.out.println("Viewing all book details...");
    }
}
```

**Child Class 2 (Manager.java):**
```java
public class Manager extends User {
    // Manager-specific attributes
    private String department;
    private int yearsOfExperience;
    
    // Constructor calls parent constructor
    public Manager(String userId, String username, String password, 
                   String fullName, String email) {
        super(userId, username, password, fullName, email, "MANAGER");
        this.department = "General";
    }
    
    // Manager-specific methods
    public void createAccount(User newUser) {
        System.out.println("Creating new account...");
    }
    
    public void addBook(Book book) {
        System.out.println("Adding new book...");
    }
}
```

**Benefits:**
- Code Reuse: Common attributes/methods defined once in parent class
- IS-A Relationship: Cashier IS-A User, Manager IS-A User
- Extensibility: Easy to add new user types (e.g., Admin, Supervisor)
- Maintainability: Changes to common features made in one place

---

## 3. ABSTRACTION

Abstraction hides implementation details and shows only essential features, using abstract classes and methods.

### Implementation in the System:

#### Example: Abstract User Class

```java
public abstract class User implements Serializable {
    // Concrete attributes
    private String userId;
    private String username;
    
    // Concrete methods
    public String getUsername() {
        return username;
    }
    
    // Abstract methods - no implementation
    public abstract void displayRole();
    public abstract boolean hasPermission(String permission);
}
```

#### Concrete Implementations:

**Cashier Implementation:**
```java
public class Cashier extends User {
    // Must implement abstract methods
    @Override
    public void displayRole() {
        System.out.println("Role: Cashier - Responsible for processing sales");
    }
    
    @Override
    public boolean hasPermission(String permission) {
        switch (permission.toLowerCase()) {
            case "view_books":
            case "search_books":
                return true;
            case "add_books":
            case "create_account":
                return false;
            default:
                return false;
        }
    }
}
```

**Manager Implementation:**
```java
public class Manager extends User {
    // Must implement abstract methods
    @Override
    public void displayRole() {
        System.out.println("Role: Manager - Full access to all operations");
    }
    
    @Override
    public boolean hasPermission(String permission) {
        return true; // Manager has all permissions
    }
}
```

**Benefits:**
- Enforces Contract: All subclasses must implement abstract methods
- Flexibility: Each subclass provides its own implementation
- Security: Different permission levels enforced through abstraction
- Design: Forces proper class design and structure

---

## 4. POLYMORPHISM

Polymorphism allows objects of different classes to be treated as objects of a common parent class, with method behavior varying based on the actual object type.

### Types of Polymorphism in the System:

#### 4.1 Method Overriding (Runtime Polymorphism)

**Example 1: Permission Checking**

```java
// In UserService or anywhere User objects are used
User user = authenticate(username, password);

// Same method call, different behavior based on object type
if (user.hasPermission("add_books")) {
    // This returns false for Cashier, true for Manager
    addBook(book);
}

// Polymorphic behavior:
Cashier cashier = new Cashier(...);
cashier.hasPermission("add_books"); // Returns false

Manager manager = new Manager(...);
manager.hasPermission("add_books"); // Returns true
```

**Example 2: Role Display**

```java
// Polymorphic method call
User user = getUserById(userId);
user.displayRole();

// If user is Cashier:
// Output: "Role: Cashier - Responsible for processing sales"

// If user is Manager:
// Output: "Role: Manager - Full access to all operations"
```

#### 4.2 Dynamic Method Dispatch

```java
public void openDashboard(User user) {
    // Runtime determination of which dashboard to open
    if (user instanceof Manager) {
        ManagerDashboard dashboard = new ManagerDashboard((Manager) user);
        dashboard.start(new Stage());
    } else if (user instanceof Cashier) {
        CashierDashboard dashboard = new CashierDashboard((Cashier) user);
        dashboard.start(new Stage());
    }
}
```

**Benefits:**
- Code Flexibility: Same method name, different implementations
- Extensibility: Easy to add new user types without changing existing code
- Runtime Decisions: Behavior determined at runtime based on object type
- Simplified Code: Treat different objects uniformly through parent class reference

---

## 5. ADDITIONAL OOP CONCEPTS

### 5.1 Interfaces

**Example: Serializable Interface**
```java
public class Book implements Serializable {
    private static final long serialVersionUID = 1L;
    // Book implementation
}

public abstract class User implements Serializable {
    private static final long serialVersionUID = 1L;
    // User implementation
}
```

**Purpose:** Enables object serialization for file storage

### 5.2 Composition

**Example: Service Classes**
```java
public class BookService {
    private List<Book> books; // BookService HAS-A list of Books
    
    public BookService() {
        this.books = FileHandler.loadBooks();
    }
}

public class UserService {
    private List<User> users; // UserService HAS-A list of Users
}
```

**Benefits:**
- HAS-A relationship
- Better flexibility than inheritance
- Easier to modify

---

## 6. DESIGN PATTERNS USED

### 6.1 Service Layer Pattern

**Purpose:** Separates business logic from UI and data access

```java
// Service Layer Classes:
- UserService: User authentication and management
- BookService: Book inventory operations
- CategoryService: Category management
```

### 6.2 Data Access Pattern

**Purpose:** Centralized data file operations

```java
public class FileHandler {
    // Centralized file operations
    public static boolean saveUsers(List<User> users) { }
    public static List<User> loadUsers() { }
    public static boolean saveBooks(List<Book> books) { }
    public static List<Book> loadBooks() { }
}
```

---

## 7. CLASS RELATIONSHIPS

### 7.1 Association
- `BookService` uses `Book` objects
- `UserService` uses `User` objects
- `ManagerDashboard` uses `Manager` object

### 7.2 Aggregation
- `BookService` HAS-A collection of `Book` objects
- `CategoryService` HAS-A collection of `Category` objects

### 7.3 Inheritance
- `Cashier` IS-A `User`
- `Manager` IS-A `User`

---

## 8. REAL-WORLD APPLICATION OF OOP CONCEPTS

### Scenario 1: User Login and Permission Check

```java
// Polymorphism in action
User authenticatedUser = userService.authenticate("john", "pass123");

// Runtime polymorphism - method behaves differently based on object type
if (authenticatedUser.hasPermission("add_books")) {
    // Only managers reach here
    bookService.addBook(newBook);
} else {
    // Cashiers reach here
    showAlert("Permission Denied");
}
```

### Scenario 2: Adding a Book (Manager Only)

```java
// Manager-specific functionality
Manager manager = (Manager) currentUser;
Book newBook = new Book("B006", "New Title", "Author", "Fiction", 19.99, 10);

// Encapsulation - using methods instead of direct field access
newBook.setPrice(19.99);
newBook.setStockQuantity(10);

// Business logic in service layer
if (bookService.addBook(newBook)) {
    // Success
}
```

### Scenario 3: Search Functionality (Cashier & Manager)

```java
// Both Cashier and Manager can search
List<Book> results = bookService.searchByTitle("Harry Potter");

// Encapsulation - accessing through getters
for (Book book : results) {
    System.out.println(book.getTitle()); // Getter used
    System.out.println(book.getPrice()); // Getter used
    System.out.println(book.isInStock()); // Business method
}
```

---

## 9. SUMMARY OF OOP BENEFITS IN THIS SYSTEM

### Modularity
- Each class has a specific responsibility
- Easy to locate and fix bugs

### Reusability
- Common User functionality inherited by Cashier and Manager
- Service classes reused across UI components

### Maintainability
- Changes to Book class don't affect User classes
- Encapsulation protects data integrity

### Scalability
- Easy to add new user types (Admin, Supervisor)
- Easy to add new features (Sales, Reports)

### Security
- Encapsulation prevents unauthorized data access
- Polymorphism enforces permission levels

---

## 10. CODE EXAMPLES SUMMARY

| OOP Concept | Classes Involved | Purpose |
|-------------|-----------------|---------|
| Encapsulation | Book, User, Category | Data hiding and controlled access |
| Inheritance | User → Cashier, Manager | Code reuse and IS-A relationship |
| Abstraction | User (abstract class) | Enforce implementation contract |
| Polymorphism | hasPermission(), displayRole() | Different behavior for different user types |
| Interface | Serializable | Enable file persistence |
| Composition | BookService, UserService | HAS-A relationship |

---

**Document Version:** 1.0  
**Last Updated:** February 2026  
**For:** City Bookshop Management System Assessment
