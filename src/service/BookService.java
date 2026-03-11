package service;

import model.*;
import util.FileHandler;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * BookService class demonstrating business logic layer with proper error handling.
 * Manages all book-related operations with role-based access control.
 *
 * <p>This service provides:
 * <ul>
 *   <li><b>Method Overloading</b>: Multiple searchBook() methods with different parameters</li>
 *   <li><b>Error Handling</b>: Try-catch blocks for all file operations</li>
 *   <li><b>Role-Based Access Control</b>: Permission checks for sensitive operations</li>
 *   <li><b>Data Validation</b>: Input validation before processing</li>
 * </ul>
 *
 * @author City Bookshop Development Team
 * @version 2.0
 */
public class BookService {

    private List<Book> books;

    /**
     * Constructs a new BookService and loads existing books from storage.
     * Handles any errors during the loading process gracefully.
     */
    public BookService() {
        try {
            this.books = FileHandler.loadBooks();
            System.out.println("Books loaded successfully. Total: " + books.size());
        } catch (Exception e) {
            System.err.println("Error loading books: " + e.getMessage());
            this.books = new ArrayList<>();
        }
    }

    /**
     * Gets all books in the inventory.
     * Returns a defensive copy to prevent external modification.
     *
     * @return list of all books (defensive copy)
     */
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    /**
     * Adds a new book to the inventory.
     * This is a Manager-only operation that requires proper permissions.
     *
     * <p><b>Role-Based Access Control</b>: Only users with "add_books" permission can execute this.
     *
     * @param book the book to add (cannot be null)
     * @param user the user performing the operation (must have add_books permission)
     * @return true if book was added successfully, false otherwise
     * @throws IllegalArgumentException if book is null or user lacks permission
     */
    public boolean addBook(Book book, User user) {
        // Input validation
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }

        // Role-based access control
        if (!user.hasPermission("add_books")) {
            throw new SecurityException("User does not have permission to add books. Manager access required.");
        }

        try {
            // Check if book ID already exists
            if (findBookById(book.getBookId()) != null) {
                System.err.println("Book with ID " + book.getBookId() + " already exists");
                return false;
            }

            books.add(book);
            boolean saved = FileHandler.saveBooks(books);

            if (saved) {
                System.out.println("Book added successfully: " + book.getTitle());
            } else {
                System.err.println("Failed to save book to storage");
            }

            return saved;
        } catch (Exception e) {
            System.err.println("Error adding book: " + e.getMessage());
            return false;
        }
    }

    /**
     * Updates an existing book's details.
     * This is a Manager-only operation that requires proper permissions.
     *
     * <p><b>Role-Based Access Control</b>: Only users with "edit_books" permission can execute this.
     *
     * @param updatedBook the book with updated information (cannot be null)
     * @param user        the user performing the operation (must have edit_books permission)
     * @return true if book was updated successfully, false otherwise
     * @throws IllegalArgumentException if updatedBook is null or user lacks permission
     */
    public boolean updateBook(Book updatedBook, User user) {
        // Input validation
        if (updatedBook == null) {
            throw new IllegalArgumentException("Updated book cannot be null");
        }
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }

        // Role-based access control
        if (!user.hasPermission("edit_books")) {
            throw new SecurityException("User does not have permission to edit books. Manager access required.");
        }

        try {
            for (int i = 0; i < books.size(); i++) {
                if (books.get(i).getBookId().equals(updatedBook.getBookId())) {
                    books.set(i, updatedBook);
                    boolean saved = FileHandler.saveBooks(books);

                    if (saved) {
                        System.out.println("Book updated successfully: " + updatedBook.getTitle());
                    } else {
                        System.err.println("Failed to save updated book to storage");
                    }

                    return saved;
                }
            }

            System.err.println("Book not found: " + updatedBook.getBookId());
            return false;
        } catch (Exception e) {
            System.err.println("Error updating book: " + e.getMessage());
            return false;
        }
    }

    /**
     * Deletes a book from the inventory.
     * This is a Manager-only operation that requires proper permissions.
     *
     * <p><b>Role-Based Access Control</b>: Only users with "delete_books" permission can execute this.
     *
     * @param bookId the ID of the book to delete (cannot be null or empty)
     * @param user   the user performing the operation (must have delete_books permission)
     * @return true if book was deleted successfully, false otherwise
     * @throws IllegalArgumentException if bookId is invalid or user lacks permission
     */
    public boolean deleteBook(String bookId, User user) {
        // Input validation
        if (bookId == null || bookId.trim().isEmpty()) {
            throw new IllegalArgumentException("Book ID cannot be null or empty");
        }
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }

        // Role-based access control
        if (!user.hasPermission("delete_books")) {
            throw new SecurityException("User does not have permission to delete books. Manager access required.");
        }

        try {
            Book book = findBookById(bookId);
            if (book != null) {
                books.remove(book);
                boolean saved = FileHandler.saveBooks(books);

                if (saved) {
                    System.out.println("Book deleted successfully: " + book.getTitle());
                } else {
                    System.err.println("Failed to save changes to storage");
                }

                return saved;
            }

            System.err.println("Book not found: " + bookId);
            return false;
        } catch (Exception e) {
            System.err.println("Error deleting book: " + e.getMessage());
            return false;
        }
    }

    /**
     * Finds a book by its unique ID.
     *
     * @param bookId the book ID to search for (cannot be null or empty)
     * @return the book if found, null otherwise
     * @throws IllegalArgumentException if bookId is null or empty
     */
    public Book findBookById(String bookId) {
        if (bookId == null || bookId.trim().isEmpty()) {
            throw new IllegalArgumentException("Book ID cannot be null or empty");
        }

        try {
            return books.stream()
                    .filter(book -> book.getBookId().equalsIgnoreCase(bookId))
                    .findFirst()
                    .orElse(null);
        } catch (Exception e) {
            System.err.println("Error finding book by ID: " + e.getMessage());
            return null;
        }
    }

    // ==================== METHOD OVERLOADING DEMONSTRATION (POLYMORPHISM) ====================

    /**
     * Searches for books by title only.
     * <p><b>Method Overloading Example 1</b>: Single parameter (title search)
     *
     * @param title the title to search for (case-insensitive, partial match)
     * @return list of books matching the title
     * @throws IllegalArgumentException if title is null or empty
     */
    public List<Book> searchBook(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Search title cannot be null or empty");
        }

        try {
            System.out.println("Searching books by title: " + title);
            return books.stream()
                    .filter(book -> book.getTitle().toLowerCase().contains(title.toLowerCase()))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            System.err.println("Error searching books by title: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Searches for books by title and category.
     * <p><b>Method Overloading Example 2</b>: Two parameters (title + category search)
     *
     * <p>Demonstrates <b>Polymorphism</b> - same method name (searchBook) but different
     * parameters and behavior than the single-parameter version.
     *
     * @param title    the title to search for (case-insensitive, partial match)
     * @param category the category to filter by (case-insensitive, exact match)
     * @return list of books matching both title and category
     * @throws IllegalArgumentException if either parameter is null or empty
     */
    public List<Book> searchBook(String title, String category) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Search title cannot be null or empty");
        }
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Search category cannot be null or empty");
        }

        try {
            System.out.println("Searching books by title: '" + title + "' and category: '" + category + "'");
            return books.stream()
                    .filter(book -> book.getTitle().toLowerCase().contains(title.toLowerCase()) &&
                                  book.getCategory().equalsIgnoreCase(category))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            System.err.println("Error searching books: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Searches for books by title within a price range.
     * <p><b>Method Overloading Example 3</b>: Three parameters with different types (title + price range)
     *
     * <p>Demonstrates <b>Polymorphism</b> - same method name (searchBook) but different
     * parameters (including double types) and behavior than other versions.
     *
     * @param title    the title to search for (case-insensitive, partial match)
     * @param minPrice minimum price (must be non-negative)
     * @param maxPrice maximum price (must be >= minPrice)
     * @return list of books matching title and within price range
     * @throws IllegalArgumentException if validation fails
     */
    public List<Book> searchBook(String title, double minPrice, double maxPrice) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Search title cannot be null or empty");
        }
        if (minPrice < 0) {
            throw new IllegalArgumentException("Minimum price cannot be negative");
        }
        if (maxPrice < minPrice) {
            throw new IllegalArgumentException("Maximum price must be greater than or equal to minimum price");
        }

        try {
            System.out.println("Searching books by title: '" + title +
                             "' with price range: $" + minPrice + " - $" + maxPrice);
            return books.stream()
                    .filter(book -> book.getTitle().toLowerCase().contains(title.toLowerCase()) &&
                                  book.getPrice() >= minPrice &&
                                  book.getPrice() <= maxPrice)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            System.err.println("Error searching books: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // ==================== ADDITIONAL SEARCH METHODS ====================

    /**
     * Searches books by title.
     * This is an alias for searchBook(String title) for backward compatibility.
     *
     * @param title the title to search for (case-insensitive, partial match)
     * @return list of books matching the title
     * @throws IllegalArgumentException if title is null or empty
     */
    public List<Book> searchByTitle(String title) {
        return searchBook(title); // Delegates to overloaded method
    }

    /**
     * Searches books by author name.
     *
     * @param author the author name to search for (case-insensitive, partial match)
     * @return list of books by the specified author
     * @throws IllegalArgumentException if author is null or empty
     */
    public List<Book> searchByAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author name cannot be null or empty");
        }

        try {
            return books.stream()
                    .filter(book -> book.getAuthor().toLowerCase().contains(author.toLowerCase()))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            System.err.println("Error searching by author: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Searches books by category.
     *
     * @param category the category name (case-insensitive, exact match)
     * @return list of books in the specified category
     * @throws IllegalArgumentException if category is null or empty
     */
    public List<Book> searchByCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Category cannot be null or empty");
        }

        try {
            return books.stream()
                    .filter(book -> book.getCategory().equalsIgnoreCase(category))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            System.err.println("Error searching by category: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Searches books within a price range.
     *
     * @param minPrice minimum price (inclusive, must be non-negative)
     * @param maxPrice maximum price (inclusive, must be >= minPrice)
     * @return list of books within the price range
     * @throws IllegalArgumentException if price validation fails
     */
    public List<Book> searchByPriceRange(double minPrice, double maxPrice) {
        if (minPrice < 0) {
            throw new IllegalArgumentException("Minimum price cannot be negative");
        }
        if (maxPrice < minPrice) {
            throw new IllegalArgumentException("Maximum price must be greater than or equal to minimum price");
        }

        try {
            return books.stream()
                    .filter(book -> book.getPrice() >= minPrice && book.getPrice() <= maxPrice)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            System.err.println("Error searching by price range: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Gets all books currently in stock.
     *
     * @return list of books with stock quantity > 0
     */
    public List<Book> getBooksInStock() {
        try {
            return books.stream()
                    .filter(Book::isInStock)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            System.err.println("Error getting books in stock: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Gets all books currently out of stock.
     *
     * @return list of books with stock quantity = 0
     */
    public List<Book> getBooksOutOfStock() {
        try {
            return books.stream()
                    .filter(book -> !book.isInStock())
                    .collect(Collectors.toList());
        } catch (Exception e) {
            System.err.println("Error getting books out of stock: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Performs a general search across multiple fields.
     * Searches in title, author, category, and ISBN fields.
     *
     * @param searchTerm the term to search for (case-insensitive)
     * @return list of books matching the search term in any field
     * @throws IllegalArgumentException if searchTerm is null or empty
     */
    public List<Book> generalSearch(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            throw new IllegalArgumentException("Search term cannot be null or empty");
        }

        try {
            String term = searchTerm.toLowerCase();
            return books.stream()
                    .filter(book ->
                        book.getTitle().toLowerCase().contains(term) ||
                        book.getAuthor().toLowerCase().contains(term) ||
                        book.getCategory().toLowerCase().contains(term) ||
                        book.getIsbn().toLowerCase().contains(term)
                    )
                    .collect(Collectors.toList());
        } catch (Exception e) {
            System.err.println("Error performing general search: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Generates the next available book ID.
     *
     * @return next book ID in format "B###" (e.g., "B001", "B002")
     */
    public String getNextBookId() {
        try {
            if (books.isEmpty()) {
                return "B001";
            }
            int maxId = books.stream()
                    .map(Book::getBookId)
                    .filter(id -> id.startsWith("B"))
                    .map(id -> id.substring(1))
                    .filter(id -> id.matches("\\d+"))
                    .mapToInt(Integer::parseInt)
                    .max()
                    .orElse(0);
            return String.format("B%03d", maxId + 1);
        } catch (Exception e) {
            System.err.println("Error generating next book ID: " + e.getMessage());
            return "B001";
        }
    }

    /**
     * Reloads all books from storage.
     * Useful after external modifications to the data files.
     */
    public void reloadBooks() {
        try {
            this.books = FileHandler.loadBooks();
            System.out.println("Books reloaded successfully. Total: " + books.size());
        } catch (Exception e) {
            System.err.println("Error reloading books: " + e.getMessage());
        }
    }

    // ==================== BACKWARD COMPATIBILITY METHODS ====================
    // These methods are provided for backward compatibility with existing UI code.
    // For production use with RBAC, use the  versions that accept a User parameter.

    /**
     * Adds a book without user permission check (backward compatibility).
     * <p><b>WARNING</b>: This method bypasses role-based access control.
     * Use {@link #addBook(Book, User)} for proper RBAC.
     *
     * @param book the book to add
     * @return true if successful, false otherwise
     * @deprecated Use {@link #addBook(Book, User)} for proper access control
     */
    @Deprecated
    public boolean addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }

        try {
            if (findBookById(book.getBookId()) != null) {
                System.err.println("Book with ID " + book.getBookId() + " already exists");
                return false;
            }

            books.add(book);
            boolean saved = FileHandler.saveBooks(books);

            if (saved) {
                System.out.println("Book added successfully: " + book.getTitle());
            } else {
                System.err.println("Failed to save book to storage");
            }

            return saved;
        } catch (Exception e) {
            System.err.println("Error adding book: " + e.getMessage());
            return false;
        }
    }

    /**
     * Updates a book without user permission check (backward compatibility).
     * <p><b>WARNING</b>: This method bypasses role-based access control.
     * Use {@link #updateBook(Book, User)} for proper RBAC.
     *
     * @param updatedBook the book with updated information
     * @return true if successful, false otherwise
     * @deprecated Use {@link #updateBook(Book, User)} for proper access control
     */
    @Deprecated
    public boolean updateBook(Book updatedBook) {
        if (updatedBook == null) {
            throw new IllegalArgumentException("Updated book cannot be null");
        }

        try {
            for (int i = 0; i < books.size(); i++) {
                if (books.get(i).getBookId().equals(updatedBook.getBookId())) {
                    books.set(i, updatedBook);
                    boolean saved = FileHandler.saveBooks(books);

                    if (saved) {
                        System.out.println("Book updated successfully: " + updatedBook.getTitle());
                    } else {
                        System.err.println("Failed to save updated book to storage");
                    }

                    return saved;
                }
            }

            System.err.println("Book not found: " + updatedBook.getBookId());
            return false;
        } catch (Exception e) {
            System.err.println("Error updating book: " + e.getMessage());
            return false;
        }
    }

    /**
     * Deletes a book without user permission check (backward compatibility).
     * <p><b>WARNING</b>: This method bypasses role-based access control.
     * Use {@link #deleteBook(String, User)} for proper RBAC.
     *
     * @param bookId the ID of the book to delete
     * @return true if successful, false otherwise
     * @deprecated Use {@link #deleteBook(String, User)} for proper access control
     */
    @Deprecated
    public boolean deleteBook(String bookId) {
        if (bookId == null || bookId.trim().isEmpty()) {
            throw new IllegalArgumentException("Book ID cannot be null or empty");
        }

        try {
            Book book = findBookById(bookId);
            if (book != null) {
                books.remove(book);
                boolean saved = FileHandler.saveBooks(books);

                if (saved) {
                    System.out.println("Book deleted successfully: " + book.getTitle());
                } else {
                    System.err.println("Failed to save changes to storage");
                }

                return saved;
            }

            System.err.println("Book not found: " + bookId);
            return false;
        } catch (Exception e) {
            System.err.println("Error deleting book: " + e.getMessage());
            return false;
        }
    }
}
