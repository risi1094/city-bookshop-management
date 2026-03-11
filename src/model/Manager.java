package model;

/**
 * Manager class demonstrating Inheritance and Polymorphism.
 * Extends the User class with manager-specific functionalities and full system access.
 *
 * <p>Managers have unrestricted permissions and can:
 * <ul>
 *   <li>Add, edit, and delete books</li>
 *   <li>Create and manage user accounts</li>
 *   <li>Manage categories</li>
 *   <li>Perform all cashier operations</li>
 *   <li>Access all system functions</li>
 * </ul>
 *
 * <p>This class demonstrates:
 * <ul>
 *   <li><b>Inheritance</b>: Extends the abstract User class</li>
 *   <li><b>Polymorphism</b>: Overrides abstract methods with manager-specific behavior</li>
 *   <li><b>Encapsulation</b>: Manages manager-specific private fields</li>
 * </ul>
 *
 * @author City Bookshop Development Team
 * @version 2.0
 * @see User
 * @see Cashier
 */
public class Manager extends User {
    private static final long serialVersionUID = 1L;

    // Manager specific fields (Encapsulation)
    private String department;
    private int yearsOfExperience;

    /**
     * Constructs a new Manager with essential fields.
     * Department defaults to "General" and years of experience to 0.
     *
     * @param userId   unique manager ID
     * @param username login username
     * @param password login password
     * @param fullName full name of the manager
     * @param email    email address
     */
    public Manager(String userId, String username, String password, String fullName, String email) {
        super(userId, username, password, fullName, email, "MANAGER");
        this.department = "General";
        this.yearsOfExperience = 0;
    }

    /**
     * Constructs a new Manager with department specification.
     * Years of experience defaults to 0.
     *
     * @param userId     unique manager ID
     * @param username   login username
     * @param password   login password
     * @param fullName   full name of the manager
     * @param email      email address
     * @param department department the manager oversees
     */
    public Manager(String userId, String username, String password, String fullName, String email, String department) {
        super(userId, username, password, fullName, email, "MANAGER");
        this.department = department != null ? department : "General";
        this.yearsOfExperience = 0;
    }

    // ==================== GETTERS AND SETTERS ====================

    /**
     * Gets the department this manager oversees.
     *
     * @return the department name
     */
    public String getDepartment() {
        return department;
    }

    /**
     * Sets the department this manager oversees.
     *
     * @param department the department name
     */
    public void setDepartment(String department) {
        this.department = department != null ? department : "General";
    }

    /**
     * Gets the years of experience this manager has.
     *
     * @return years of experience
     */
    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    /**
     * Sets the years of experience with validation.
     *
     * @param yearsOfExperience years of experience (must be non-negative)
     * @throws IllegalArgumentException if years is negative
     */
    public void setYearsOfExperience(int yearsOfExperience) {
        if (yearsOfExperience < 0) {
            throw new IllegalArgumentException("Years of experience cannot be negative");
        }
        this.yearsOfExperience = yearsOfExperience;
    }

    // ==================== IMPLEMENTED ABSTRACT METHODS (POLYMORPHISM) ====================

    /**
     * Displays the manager's role information.
     * Overrides the abstract method from User class.
     *
     * <p>Demonstrates <b>Polymorphism</b> - same method signature but different implementation
     * than Cashier's displayRole().
     */
    @Override
    public void displayRole() {
        System.out.println("Role: Manager - Full access to manage books, users, and system operations");
        System.out.println("Department: " + department);
        if (yearsOfExperience > 0) {
            System.out.println("Experience: " + yearsOfExperience + " years");
        }
    }

    /**
     * Checks if the manager has a specific permission.
     * Managers have ALL permissions in the system.
     *
     * <p>Demonstrates <b>Polymorphism</b> - same method signature but different implementation
     * than Cashier's hasPermission().
     *
     * @param permission the permission to check (any permission string)
     * @return always returns true (managers have unrestricted access)
     */
    @Override
    public boolean hasPermission(String permission) {
        // Manager has all permissions (including all cashier permissions)
        return true;
    }

    // ==================== MANAGER-SPECIFIC METHODS ====================

    /**
     * Creates a new user account in the system.
     * This is a manager-only operation.
     *
     * @param newUser the user to create
     */
    public void createAccount(User newUser) {
        System.out.println("Creating new account for: " + newUser.getUsername());
    }

    /**
     * Adds a new book to the inventory.
     * This is a manager-only operation.
     *
     * @param book the book to add
     */
    public void addBook(Book book) {
        System.out.println("Adding new book: " + book.getTitle());
    }

    /**
     * Adds a new category to the system.
     * This is a manager-only operation.
     *
     * @param category the category to add
     */
    public void addCategory(Category category) {
        System.out.println("Adding new category: " + category.getCategoryName());
    }

    /**
     * Views all book details in the inventory.
     * Managers can also perform all cashier operations.
     */
    public void viewBookDetails() {
        System.out.println("Manager viewing all book details...");
    }

    /**
     * Searches for books by criteria.
     * Managers can also perform all cashier operations.
     *
     * @param criteria the search criteria
     */
    public void searchBook(String criteria) {
        System.out.println("Manager searching books by: " + criteria);
    }

    /**
     * Returns a string representation of the Manager object.
     *
     * @return formatted string with manager details
     */
    @Override
    public String toString() {
        return "Manager{" +
                "userId='" + getUserId() + '\'' +
                ", username='" + getUsername() + '\'' +
                ", fullName='" + getFullName() + '\'' +
                ", department='" + department + '\'' +
                ", experience=" + yearsOfExperience + " years" +
                '}';
    }
}
