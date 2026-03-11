 package model;

import java.io.Serializable;

public class Category implements Serializable {
    private static final long serialVersionUID = 1L;

    private String categoryId;
    private String categoryName;
    private String description;
    private int bookCount;

    // ✅ Needed for file loading / reflection / dashboard safety
    public Category() {
        this.categoryId = null;
        this.categoryName = "Unnamed";
        this.description = "";
        this.bookCount = 0;
    }

    // ✅ Optional constructor used by some UIs/services
    public Category(String categoryName) {
        validateCategoryName(categoryName);
        this.categoryId = null;          // allow null until service sets it
        this.categoryName = categoryName.trim();
        this.description = "";
        this.bookCount = 0;
    }

    // ✅ Your original constructor (kept)
    public Category(String categoryId, String categoryName) {
        validateCategoryId(categoryId);
        validateCategoryName(categoryName);

        this.categoryId = categoryId.trim();
        this.categoryName = categoryName.trim();
        this.description = "";
        this.bookCount = 0;
    }

    // ✅ Your original constructor (kept)
    public Category(String categoryId, String categoryName, String description) {
        validateCategoryId(categoryId);
        validateCategoryName(categoryName);

        this.categoryId = categoryId.trim();
        this.categoryName = categoryName.trim();
        this.description = (description != null) ? description : "";
        this.bookCount = 0;
    }

    // ==================== VALIDATION METHODS ====================

    private void validateCategoryId(String categoryId) {
        if (categoryId == null || categoryId.trim().isEmpty()) {
            throw new IllegalArgumentException("Category ID cannot be null or empty");
        }
    }

    private void validateCategoryName(String categoryName) {
        if (categoryName == null || categoryName.trim().isEmpty()) {
            throw new IllegalArgumentException("Category name cannot be null or empty");
        }
    }

    private void validateBookCount(int bookCount) {
        if (bookCount < 0) {
            throw new IllegalArgumentException("Book count cannot be negative. Provided: " + bookCount);
        }
    }

    // ==================== GETTERS AND SETTERS ====================

    public String getCategoryId() { return categoryId; }

    // ✅ allow null only for early stage; but prevent empty string
    public void setCategoryId(String categoryId) {
        if (categoryId == null) {
            this.categoryId = null;
            return;
        }
        validateCategoryId(categoryId);
        this.categoryId = categoryId.trim();
    }

    public String getCategoryName() { return categoryName; }

    public void setCategoryName(String categoryName) {
        validateCategoryName(categoryName);
        this.categoryName = categoryName.trim();
    }

    public String getDescription() { return description; }

    public void setDescription(String description) {
        this.description = description != null ? description : "";
    }

    public int getBookCount() { return bookCount; }

    public void setBookCount(int bookCount) {
        validateBookCount(bookCount);
        this.bookCount = bookCount;
    }

    // ==================== BUSINESS METHODS ====================

    public void incrementBookCount() { this.bookCount++; }

    public void decrementBookCount() {
        if (this.bookCount > 0) this.bookCount--;
    }

    public boolean hasBooks() { return this.bookCount > 0; }

    // ✅ Dashboard-க்கு பெயர் காட்ட best (JList, ComboBox)
    @Override
    public String toString() {
        return categoryName;
    }
}