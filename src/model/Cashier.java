package model;

/**
 * Cashier class demonstrating Inheritance and Polymorphism.
 * Extends the User class with cashier-specific functionalities and limited permissions.
 *
 * <p>Cashiers have restricted permissions and can:
 * <ul>
 *   <li>View books and search inventory</li>
 *   <li>Process sales transactions</li>
 *   <li>Check stock  levels</li>
 * </ul>
 *
 * <p>Cashiers CANNOT:
 * <ul>
 *   <li>Add, edit, or delete books</li>
 *   <li>Create or manage user accounts</li>
 *   <li>Manage categories</li>
 * </ul>
 *
 * <p>This class demonstrates:
 * <ul>
 *   <li><b>Inheritance</b>: Extends the abstract User class</li>
 *   <li><b>Polymorphism</b>: Overrides abstract methods with cashier-specific behavior</li>
 *   <li><b>Encapsulation</b>: Manages cashier-specific private fields</li>
 * </ul>
 *
 * @author City Bookshop Development Team
 * @version 2.0
 * @see User
 * @see Manager
 */
public class Cashier extends User {
    private static final long serialVersionUID = 1L;

    // Cashier specific fields (Encapsulation)
    private String shiftTime;
    private double salesCount;

    /**
     * Constructs a new Cashier with essential fields.
     * Shift time defaults to empty and sales count to 0.
     *
     * @param userId   unique cashier ID
     * @param username login username
     * @param password login password
     * @param fullName full name of the cashier
     * @param email    email address
     */
    public Cashier(String userId, String username, String password, String fullName, String email) {
        super(userId, username, password, fullName, email, "CASHIER");
        this.shiftTime = "";
        this.salesCount = 0.0;
    }

    /**
     * Constructs a new Cashier with shift time specification.
     * Sales count defaults to 0.
     *
     * @param userId    unique cashier ID
     * @param username  login username
     * @param password  login password
     * @param fullName  full name of the cashier
     * @param email     email address
     * @param shiftTime the shift time assignment (e.g., "Morning", "Evening")
     */
    public Cashier(String userId, String username, String password, String fullName, String email, String shiftTime) {
        super(userId, username, password, fullName, email, "CASHIER");
        this.shiftTime = shiftTime != null ? shiftTime : "";
        this.salesCount = 0.0;
    }

    // ==================== GETTERS AND SETTERS ====================

    /**
     * Gets the shift time assignment for this cashier.
     *
     * @return the shift time (e.g., "Morning", "Evening", "Night")
     */
    public String getShiftTime() {
        return shiftTime;
    }

    /**
     * Sets the shift time assignment for this cashier.
     *
     * @param shiftTime the shift time assignment
     */
    public void setShiftTime(String shiftTime) {
        this.shiftTime = shiftTime != null ? shiftTime : "";
    }

    /**
     * Gets the total sales count processed by this cashier.
     *
     * @return the sales count
     */
    public double getSalesCount() {
        return salesCount;
    }

    /**
     * Sets the sales count with validation.
     *
     * @param salesCount the sales count (must be non-negative)
     * @throws IllegalArgumentException if salesCount is negative
     */
    public void setSalesCount(double salesCount) {
        if (salesCount < 0) {
            throw new IllegalArgumentException("Sales count cannot be negative");
        }
        this.salesCount = salesCount;
    }

    // ==================== IMPLEMENTED ABSTRACT METHODS (POLYMORPHISM) ====================

    /**
     * Displays the cashier's role information.
     * Overrides the abstract method from User class.
     *
     * <p>Demonstrates <b>Polymorphism</b> - same method signature but different implementation
     * than Manager's displayRole().
     */
    @Override
    public void displayRole() {
        System.out.println("Role: Cashier - Responsible for processing sales and managing transactions");
        if (!shiftTime.isEmpty()) {
            System.out.println("Shift: " + shiftTime);
        }
        if (salesCount > 0) {
            System.out.println("Total Sales: " + salesCount);
        }
    }

    /**
     * Checks if the cashier has a specific permission.
     * Cashiers have LIMITED permissions based on their role.
     *
     * <p>Demonstrates <b>Polymorphism</b> - same method signature but different implementation
     * than Manager's hasPermission().
     *
     * @param permission the permission to check
     * @return true if the cashier has the permission, false otherwise
     */
    @Override
    public boolean hasPermission(String permission) {
        // Cashier permissions (read-only and sales operations)
        switch (permission.toLowerCase()) {
            case "view_books":
            case "search_books":
            case "view_stock":
            case "process_sale":
            case "view_categories":
                return true;

            // Operations NOT allowed for cashiers
            case "add_books":
            case "edit_books":
            case "delete_books":
            case "create_account":
            case "manage_users":
            case "add_categories":
            case "delete_categories":
                return false;

            default:
                return false;
        }
    }

    // ==================== CASHIER-SPECIFIC METHODS ====================

    /**
     * Views book details in the inventory.
     * This is a basic operation available to cashiers.
     */
    public void viewBookDetails() {
        System.out.println("Viewing all book details...");
    }

    /**
     * Searches for books by criteria.
     * This is a basic operation available to cashiers.
     *
     * @param criteria the search criteria
     */
    public void searchBook(String criteria) {
        System.out.println("Searching books by: " + criteria);
    }

    /**
     * Processes a sale transaction.
     * Cashiers are responsible for handling customer purchases.
     *
     * @param amount the sale amount
     * @throws IllegalArgumentException if amount is negative or zero
     */
    public void processSale(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Sale amount must be positive");
        }
        this.salesCount += amount;
        System.out.println("Sale processed: $" + amount);
        System.out.println("Total sales: $" + salesCount);
    }

    /**
     * Returns a string representation of the Cashier object.
     *
     * @return formatted string with cashier details
     */
    @Override
    public String toString() {
        return "Cashier{" +
                "userId='" + getUserId() + '\'' +
                ", username='" + getUsername() + '\'' +
                ", fullName='" + getFullName() + '\'' +
                ", shift='" + shiftTime + '\'' +
                ", sales=" + salesCount +
                '}';
    }
}
