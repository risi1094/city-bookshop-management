# City Bookshop Management System - User Manual

## Table of Contents
1. [System Overview](#system-overview)
2. [Getting Started](#getting-started)
3. [Login](#login)
4. [Cashier Functions](#cashier-functions)
5. [Manager Functions](#manager-functions)
6. [Troubleshooting](#troubleshooting)

---

## 1. System Overview

The City Bookshop Management System is a desktop application designed to manage bookshop operations including inventory management, user management, and book categorization.

### User Roles
- **Cashier**: Limited access to view and search books
- **Manager**: Full access including adding books, categories, and users

---

## 2. Getting Started

### System Requirements
- Java 8 or higher installed
- JavaFX library configured
- Minimum 4GB RAM
- 100MB free disk space

### Installation
1. Extract the application files to a folder (e.g., `D:\City Bookshop`)
2. Ensure the `src` folder contains all Java source files
3. Create a `data` folder (will be auto-created on first run)

### Running the Application

**Option 1: Using Command Line**
```bash
cd "D:\City Bookshop\src"
javac -d ../bin main/*.java model/*.java service/*.java util/*.java ui/*.java
cd ../bin
java main.CityBookshopApp
```

**Option 2: Using IDE**
1. Import the project into your IDE (IntelliJ IDEA, Eclipse, or NetBeans)
2. Configure JavaFX libraries
3. Run `CityBookshopApp.java`

---

## 3. Login

### First Time Login

When you first run the application, default accounts are automatically created:

**Manager Account:**
- Username: `admin`
- Password: `admin123`

**Cashier Account:**
- Username: `cashier`
- Password: `cash123`

### Login Steps
1. Launch the application
2. Enter your username and password
3. Click the **Login** button
4. You will be directed to your respective dashboard

### Security Note
- Change default passwords after first login
- Passwords are case-sensitive
- Keep your credentials secure

---

## 4. Cashier Functions

After logging in as a cashier, you will see the Cashier Dashboard.

### 4.1 Viewing All Books

**Steps:**
1. The main table displays all books in the inventory
2. View details including:
   - Book ID
   - Title
   - Author
   - Category
   - Price
   - Stock Quantity
   - ISBN

### 4.2 Searching for Books

**Search by Different Criteria:**

1. **General Search (All Fields):**
   - Select "All" from the search type dropdown
   - Enter search term (searches title, author, category, ISBN)
   - Click **Search**

2. **Search by Title:**
   - Select "Title" from dropdown
   - Enter book title or partial title
   - Click **Search**

3. **Search by Author:**
   - Select "Author" from dropdown
   - Enter author name
   - Click **Search**

4. **Search by Category:**
   - Select "Category" from dropdown
   - Enter category name (e.g., Fiction, Science)
   - Click **Search**

5. **Search by Price Range:**
   - Select "Price Range" from dropdown
   - Enter minimum price
   - Enter maximum price
   - Click **Search**

### 4.3 Viewing Book Details

**Steps:**
1. Select a book from the table by clicking on it
2. Click the **View Details** button
3. A popup window displays complete book information:
   - Book ID, Title, Author
   - ISBN, Category
   - Price, Stock
   - Publisher, Year Published
   - Description

### 4.4 Viewing Stock Information

**Steps:**
1. Check the "Stock" column in the main table
2. Books with stock > 0 are available
3. Books with stock = 0 are out of stock

### 4.5 Refreshing Data

**Steps:**
1. Click the **Refresh** button to reload the latest data
2. Useful when multiple users are updating the system

### 4.6 Logging Out

**Steps:**
1. Click the **Logout** button
2. Confirm logout in the popup dialog
3. You will be returned to the login screen

---

## 5. Manager Functions

Managers have access to all cashier functions plus additional management features.

### 5.1 Dashboard Overview

The Manager Dashboard has three tabs:
1. **Books Management** - Manage book inventory
2. **Categories** - Manage book categories
3. **User Management** - Manage system users

---

### 5.2 Books Management

#### 5.2.1 Adding a New Book

**Steps:**
1. Go to the "Books Management" tab
2. Click the **Add Book** button
3. Fill in the book details form:
   - **Title**: Book title (required)
   - **Author**: Author name (required)
   - **ISBN**: International Standard Book Number
   - **Category**: Select from dropdown (required)
   - **Price**: Book price in dollars (required)
   - **Stock**: Initial stock quantity (required)
   - **Publisher**: Publishing company
   - **Year**: Year of publication
   - **Description**: Brief description of the book
4. Click **Add** to save
5. The book will appear in the inventory table

**Notes:**
- Book ID is auto-generated
- All required fields must be filled
- Price must be a valid decimal number
- Stock must be a whole number

#### 5.2.2 Editing a Book

**Steps:**
1. Select the book you want to edit from the table
2. Click the **Edit Book** button
3. Modify the desired fields
4. Click **Save** to update
5. Changes are immediately reflected

#### 5.2.3 Deleting a Book

**Steps:**
1. Select the book you want to delete
2. Click the **Delete Book** button
3. Confirm deletion in the popup dialog
4. The book is permanently removed from inventory

**Warning:** Deletion cannot be undone!

#### 5.2.4 Viewing Book Details

Same as cashier function - select a book and click **View Details**

#### 5.2.5 Searching for Books

Same as cashier search functionality

---

### 5.3 Category Management

#### 5.3.1 Viewing Categories

**Steps:**
1. Click on the **Categories** tab
2. View all existing categories in the list
3. Each entry shows category name and ID

#### 5.3.2 Adding a New Category

**Steps:**
1. In the Categories tab, click **Add Category**
2. Fill in the category details:
   - **Category Name**: Unique name (required)
   - **Description**: Brief description (optional)
3. Click **Add** to save
4. New category appears in the list and becomes available for books

**Default Categories:**
- Fiction
- Non-Fiction
- Science
- History
- Biography
- Children

**Notes:**
- Category names must be unique
- Category ID is auto-generated
- Existing categories cannot be edited or deleted if books are assigned to them

#### 5.3.3 Refreshing Categories

**Steps:**
1. Click the **Refresh** button in the Categories tab
2. Reloads the latest category list

---

### 5.4 User Management

#### 5.4.1 Viewing Users

**Steps:**
1. Click on the **User Management** tab
2. View all system users in the table
3. Information displayed:
   - User ID
   - Username
   - Full Name
   - Email
   - User Type (CASHIER or MANAGER)

#### 5.4.2 Creating a New User Account

**Steps:**
1. In the User Management tab, click **Add User**
2. Fill in the user details:
   - **Username**: Login username (required, must be unique)
   - **Password**: User password (required)
   - **Full Name**: User's full name (required)
   - **Email**: User's email address (required)
   - **User Type**: Select CASHIER or MANAGER (required)
3. Click **Create** to save
4. New user can immediately log in with these credentials

**User Types:**
- **CASHIER**: Limited access (view and search only)
- **MANAGER**: Full access (all functions)

**Notes:**
- User ID is auto-generated (M001, M002 for managers; C001, C002 for cashiers)
- Usernames must be unique
- Passwords should be strong and secure

#### 5.4.3 Refreshing User List

**Steps:**
1. Click the **Refresh** button in the User Management tab
2. Reloads the latest user list

---

### 5.5 Logging Out

**Steps:**
1. Go to the User Management tab
2. Click the **Logout** button
3. Confirm logout in the popup dialog
4. You will be returned to the login screen

---

## 6. Troubleshooting

### Common Issues and Solutions

#### Issue 1: Application Won't Start
**Solution:**
- Ensure Java 8 or higher is installed
- Check JavaFX is properly configured
- Verify all source files are present

#### Issue 2: Login Failed
**Solutions:**
- Check username and password are correct
- Usernames and passwords are case-sensitive
- Use default credentials if first time: admin/admin123

#### Issue 3: Data Not Saving
**Solutions:**
- Ensure you have write permissions to the data folder
- Check disk space is available
- Verify the data folder exists

#### Issue 4: Books/Users Not Appearing
**Solutions:**
- Click the Refresh button
- Log out and log back in
- Check file permissions on data files

#### Issue 5: Cannot Add Book - Category Not Available
**Solutions:**
- First add the category in the Categories tab
- Refresh the categories list
- Try reloading the books management tab

#### Issue 6: Search Returns No Results
**Solutions:**
- Verify search term is correct
- Try "All" search type for broader results
- Click "Clear" and refresh the data

### Getting Help

If you encounter issues not listed here:
1. Check the README.md file for technical details
2. Verify system requirements are met
3. Ensure all data files are not corrupted
4. Restart the application

---

## Best Practices

### For Cashiers
1. Always verify book details before providing information
2. Use specific search criteria for faster results
3. Refresh data regularly when multiple users are active
4. Log out when leaving your workstation

### For Managers
1. Regularly backup data files (users.dat, books.dat, categories.dat)
2. Create strong passwords for new users
3. Verify book information before adding to inventory
4. Review stock levels regularly
5. Add categories before adding books in new categories
6. Train cashiers on proper system usage

### Security Recommendations
1. Change default passwords immediately
2. Don't share login credentials
3. Log out when finished
4. Create separate accounts for each user
5. Regularly review user accounts

---

## Keyboard Shortcuts

- **Enter**: Submit login / Execute search
- **Tab**: Navigate between fields
- **Esc**: Close dialogs/popups

---

## Contact Information

For technical support or questions about the system:
- System Administrator: admin@citybookshop.com
- Technical Support: support@citybookshop.com

---

**Version:** 1.0  
**Last Updated:** February 2026  
**Document Type:** User Manual  

---

## Appendix: Data File Locations

- User Data: `data/users.dat`
- Book Data: `data/books.dat`
- Category Data: `data/categories.dat`

**Important:** Do not manually edit these files as they are in binary format. Use the application interface for all data modifications.
