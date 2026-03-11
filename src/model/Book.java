package model;

import java.io.Serializable;
import java.util.Calendar;

/**
 * Book class demonstrating Encapsulation and Input Validation.
 * Represents a book in the bookshop inventory with robust data validation.
 *
 * <p>This class ensures data integrity by validating all inputs:
 * <ul>
 *   <li>Prices must be non-negative</li>
 *   <li>Stock quantities must be non-negative integers</li>
 *   <li>Required fields (title, author) cannot be null or empty</li>
 *   <li>Year published must be reasonable (1000 to current year + 1)</li>
 * </ul>
 *
 * @author City Bookshop Development Team
 * @version 2.0
 */
public class Book implements Serializable {
    private static final long serialVersionUID = 1L;

    // Encapsulation: Private fields
    private String bookId;
    private String title;
    private String author;
    private String isbn;
    private String category;
    private double price;
    private int stockQuantity;
    private String publisher;
    private int yearPublished;
    private String description;

    /**
     * Constructor with essential fields.
     * Creates a new Book instance with basic required information.
     *
     * @param bookId        unique identifier for the book (cannot be null or empty)
     * @param title         title of the book (cannot be null or empty)
     * @param author        author of the book (cannot be null or empty)
     * @param category      category/genre of the book (cannot be null or empty)
     * @param price         price of the book (must be non-negative)
     * @param stockQuantity available stock quantity (must be non-negative)
     * @throws IllegalArgumentException if any validation fails
     */
    public Book(String bookId, String title, String author, String category, double price, int stockQuantity) {
        validateBookId(bookId);
        validateTitle(title);
        validateAuthor(author);
        validateCategory(category);
        validatePrice(price);
        validateStockQuantity(stockQuantity);

        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.isbn = "";
        this.publisher = "";
        this.yearPublished = 0;
        this.description = "";
    }

    /**
     * Constructor with all fields.
     * Creates a new Book instance with complete information.
     *
     * @param bookId        unique identifier for the book
     * @param title         title of the book
     * @param author        author of the book
     * @param isbn          International Standard Book Number
     * @param category      category/genre of the book
     * @param price         price of the book (must be non-negative)
     * @param stockQuantity available stock quantity (must be non-negative)
     * @param publisher     publisher name
     * @param yearPublished year the book was published (1000 to current year + 1)
     * @param description   brief description of the book
     * @throws IllegalArgumentException if any validation fails
     */
    public Book(String bookId, String title, String author, String isbn, String category,
                double price, int stockQuantity, String publisher, int yearPublished, String description) {
        validateBookId(bookId);
        validateTitle(title);
        validateAuthor(author);
        validateCategory(category);
        validatePrice(price);
        validateStockQuantity(stockQuantity);
        validateYearPublished(yearPublished);

        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isbn = isbn != null ? isbn : "";
        this.category = category;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.publisher = publisher != null ? publisher : "";
        this.yearPublished = yearPublished;
        this.description = description != null ? description : "";
    }

    // ==================== VALIDATION METHODS ====================

    /**
     * Validates the book ID is not null or empty.
     *
     * @param bookId the book ID to validate
     * @throws IllegalArgumentException if bookId is null or empty
     */
    private void validateBookId(String bookId) {
        if (bookId == null || bookId.trim().isEmpty()) {
            throw new IllegalArgumentException("Book ID cannot be null or empty");
        }
    }

    /**
     * Validates the title is not null or empty.
     *
     * @param title the title to validate
     * @throws IllegalArgumentException if title is null or empty
     */
    private void validateTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }
    }

    /**
     * Validates the author is not null or empty.
     *
     * @param author the author to validate
     * @throws IllegalArgumentException if author is null or empty
     */
    private void validateAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be null or empty");
        }
    }

    /**
     * Validates the category is not null or empty.
     *
     * @param category the category to validate
     * @throws IllegalArgumentException if category is null or empty
     */
    private void validateCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Category cannot be null or empty");
        }
    }

    /**
     * Validates the price is non-negative.
     *
     * @param price the price to validate
     * @throws IllegalArgumentException if price is negative
     */
    private void validatePrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative. Provided: " + price);
        }
    }

    /**
     * Validates the stock quantity is non-negative.
     *
     * @param stockQuantity the stock quantity to validate
     * @throws IllegalArgumentException if stockQuantity is negative
     */
    private void validateStockQuantity(int stockQuantity) {
        if (stockQuantity < 0) {
            throw new IllegalArgumentException("Stock quantity cannot be negative. Provided: " + stockQuantity);
        }
    }

    /**
     * Validates the year published is within a reasonable range.
     *
     * @param yearPublished the year to validate
     * @throws IllegalArgumentException if year is outside reasonable range (1000 to current year + 1)
     */
    private void validateYearPublished(int yearPublished) {
        if (yearPublished != 0) { // Allow 0 as default/empty value
            int currentYear = Calendar.getInstance().get(Calendar.YEAR);
            if (yearPublished < 1000 || yearPublished > currentYear + 1) {
                throw new IllegalArgumentException(
                    "Year published must be between 1000 and " + (currentYear + 1) + ". Provided: " + yearPublished
                );
            }
        }
    }

    // ==================== GETTERS AND SETTERS (ENCAPSULATION) ====================

    /**
     * Gets the unique book ID.
     *
     * @return the book ID
     */
    public String getBookId() {
        return bookId;
    }

    /**
     * Sets the book ID with validation.
     *
     * @param bookId the new book ID (cannot be null or empty)
     * @throws IllegalArgumentException if bookId is invalid
     */
    public void setBookId(String bookId) {
        validateBookId(bookId);
        this.bookId = bookId;
    }

    /**
     * Gets the book title.
     *
     * @return the book title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the book title with validation.
     *
     * @param title the new title (cannot be null or empty)
     * @throws IllegalArgumentException if title is invalid
     */
    public void setTitle(String title) {
        validateTitle(title);
        this.title = title;
    }

    /**
     * Gets the book author.
     *
     * @return the author name
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Sets the book author with validation.
     *
     * @param author the new author (cannot be null or empty)
     * @throws IllegalArgumentException if author is invalid
     */
    public void setAuthor(String author) {
        validateAuthor(author);
        this.author = author;
    }

    /**
     * Gets the ISBN (International Standard Book Number).
     *
     * @return the ISBN
     */
    public String getIsbn() {
        return isbn;
    }

    /**
     * Sets the ISBN.
     *
     * @param isbn the new ISBN
     */
    public void setIsbn(String isbn) {
        this.isbn = isbn != null ? isbn : "";
    }

    /**
     * Gets the book category.
     *
     * @return the category
     */
    public String getCategory() {
        return category;
    }

    /**
     * Sets the book category with validation.
     *
     * @param category the new category (cannot be null or empty)
     * @throws IllegalArgumentException if category is invalid
     */
    public void setCategory(String category) {
        validateCategory(category);
        this.category = category;
    }

    /**
     * Gets the book price.
     *
     * @return the price
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets the book price with validation.
     *
     * @param price the new price (must be non-negative)
     * @throws IllegalArgumentException if price is negative
     */
    public void setPrice(double price) {
        validatePrice(price);
        this.price = price;
    }

    /**
     * Gets the current stock quantity.
     *
     * @return the stock quantity
     */
    public int getStockQuantity() {
        return stockQuantity;
    }

    /**
     * Sets the stock quantity with validation.
     *
     * @param stockQuantity the new stock quantity (must be non-negative)
     * @throws IllegalArgumentException if stockQuantity is negative
     */
    public void setStockQuantity(int stockQuantity) {
        validateStockQuantity(stockQuantity);
        this.stockQuantity = stockQuantity;
    }

    /**
     * Gets the publisher name.
     *
     * @return the publisher
     */
    public String getPublisher() {
        return publisher;
    }

    /**
     * Sets the publisher name.
     *
     * @param publisher the new publisher
     */
    public void setPublisher(String publisher) {
        this.publisher = publisher != null ? publisher : "";
    }

    /**
     * Gets the year the book was published.
     *
     * @return the year published
     */
    public int getYearPublished() {
        return yearPublished;
    }

    /**
     * Sets the year published with validation.
     *
     * @param yearPublished the year (must be between 1000 and current year + 1, or 0 for empty)
     * @throws IllegalArgumentException if year is outside valid range
     */
    public void setYearPublished(int yearPublished) {
        validateYearPublished(yearPublished);
        this.yearPublished = yearPublished;
    }

    /**
     * Gets the book description.
     *
     * @return the description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the book description.
     *
     * @param description the new description
     */
    public void setDescription(String description) {
        this.description = description != null ? description : "";
    }

    // ==================== BUSINESS METHODS ====================

    /**
     * Checks if the book is currently in stock.
     *
     * @return true if stock quantity is greater than 0, false otherwise
     */
    public boolean isInStock() {
        return stockQuantity > 0;
    }

    /**
     * Increases the stock quantity by the specified amount.
     *
     * @param quantity the amount to increase (must be positive)
     * @throws IllegalArgumentException if quantity is not positive
     */
    public void increaseStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity to increase must be positive. Provided: " + quantity);
        }
        this.stockQuantity += quantity;
    }

    /**
     * Decreases the stock quantity by the specified amount.
     *
     * @param quantity the amount to decrease (must be positive and not exceed current stock)
     * @return true if decrease was successful, false if insufficient stock
     * @throws IllegalArgumentException if quantity is not positive
     */
    public boolean decreaseStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity to decrease must be positive. Provided: " + quantity);
        }
        if (this.stockQuantity >= quantity) {
            this.stockQuantity -= quantity;
            return true;
        }
        return false;
    }

    /**
     * Returns a string representation of the Book object.
     *
     * @return formatted string with book details
     */
    @Override
    public String toString() {
        return "Book{" +
                "bookId='" + bookId + '\'' +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                ", stock=" + stockQuantity +
                '}';
    }
}
