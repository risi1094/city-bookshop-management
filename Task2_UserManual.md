# City Bookshop Management System - User Manual

**Version**: 2.0 - Production Ready
**Document Type**: End-User Guide
**Last Updated**: February 2026
**Intended Audience**: Bookshop Managers and Cashiers

---

## Table of Contents

1. [Introduction](#1-introduction)
2. [System Requirements](#2-system-requirements)
3. [Getting Started](#3-getting-started)
   - 3.1 [Installation and Setup](#31-installation-and-setup)
   - 3.2 [Logging In](#32-logging-in)
4. [Manager Functionalities](#4-manager-functionalities)
   - 4.1 [Accessing the Manager Dashboard](#41-accessing-the-manager-dashboard)
   - 4.2 [Creating New User Accounts](#42-creating-new-user-accounts)
   - 4.3 [Adding New Books](#43-adding-new-books)
   - 4.4 [Managing Categories](#44-managing-categories)
   - 4.5 [Editing Book Information](#45-editing-book-information)
   - 4.6 [Deleting Books](#46-deleting-books)
   - 4.7 [Managing User Accounts](#47-managing-user-accounts)
5. [Cashier Functionalities](#5-cashier-functionalities)
   - 5.1 [Accessing the Cashier Dashboard](#51-accessing-the-cashier-dashboard)
   - 5.2 [Viewing All Books](#52-viewing-all-books)
   - 5.3 [Searching for Books](#53-searching-for-books)
   - 5.4 [Checking Stock Availability](#54-checking-stock-availability)
6. [Error Handling and Tips](#6-error-handling-and-tips)
   - 6.1 [Common Error Messages](#61-common-error-messages)
   - 6.2 [Input Validation Guidelines](#62-input-validation-guidelines)
   - 6.3 [Best Practices](#63-best-practices)
7. [Troubleshooting](#7-troubleshooting)
8. [Frequently Asked Questions (FAQ)](#8-frequently-asked-questions-faq)
9. [Appendix](#9-appendix)
   - 9.1 [Default Login Credentials](#91-default-login-credentials)
   - 9.2 [Data Storage Location](#92-data-storage-location)
   - 9.3 [Support Information](#93-support-information)

---

## 1. Introduction

Welcome to the **City Bookshop Management System** User Manual. This comprehensive guide provides step-by-step instructions for using the bookshop management application effectively.

### 1.1 What is the City Bookshop Management System?

The City Bookshop Management System is a desktop application designed to streamline bookshop operations, including:

- **Inventory Management**: Track books, prices, stock quantities, and categories
- **User Management**: Create and manage staff accounts (Managers and Cashiers)
- **Search Functionality**: Find books quickly by title, author, category, or price range
- **Role-Based Access**: Different permissions for Managers and Cashiers
- **Data Persistence**: All data is automatically saved and preserved across sessions

### 1.2 User Roles

The system supports two types of users:

| Role | Permissions |
|------|-------------|
| **Manager** | Full access to all features: create accounts, add/edit/delete books, manage categories, view all data |
| **Cashier** | Limited access: view books, search inventory, check stock availability (read-only) |

### 1.3 What This Manual Covers

This manual provides:
- Installation and login instructions
- Detailed step-by-step guides for all features
- Screenshots and visual references (marked as placeholders)
- Error handling and troubleshooting tips
- Best practices for efficient system use

---

## 2. System Requirements

To run the City Bookshop Management System, your computer must meet the following requirements:

### 2.1 Minimum Requirements

| Component | Requirement |
|-----------|-------------|
| **Operating System** | Windows 7 or later, macOS 10.10+, Linux (with GUI support) |
| **Java Runtime Environment** | JRE 8 or later (JRE 17 recommended) |
| **RAM** | 512 MB minimum (1 GB recommended) |
| **Disk Space** | 50 MB for application + data files |
| **Display** | 1024x768 resolution minimum |

### 2.2 Checking Java Installation

Before running the application, verify that Java is installed:

**On Windows:**
1. Open Command Prompt (press `Win + R`, type `cmd`, press Enter)
2. Type: `java -version`
3. Press Enter

**On macOS/Linux:**
1. Open Terminal
2. Type: `java -version`
3. Press Enter

**Expected Output:**
```
java version "17.0.x" (or higher)
Java(TM) SE Runtime Environment
```

If Java is not installed, download it from: [https://www.oracle.com/java/technologies/downloads/](https://www.oracle.com/java/technologies/downloads/)

### 2.3 Installation Location

The application should be installed in a directory with read/write permissions, such as:
- Windows: `C:\Program Files\City Bookshop\` or `D:\City Bookshop\`
- macOS: `/Applications/CityBookshop/`
- Linux: `/opt/citybookshop/` or `~/citybookshop/`

---

## 3. Getting Started

### 3.1 Installation and Setup

#### Step 1: Extract Application Files

1. Locate the City Bookshop application package (ZIP file)
2. Extract all files to your desired installation directory
3. Ensure the following files are present:
   - `compile.bat` or `compile.sh` (compilation script)
   - `run.bat` or `run.sh` (execution script)
   - `src/` folder (source code)
   - `data/` folder (created automatically on first run)

#### Step 2: Compile the Application (First-Time Setup)

**On Windows:**
1. Navigate to the installation directory (e.g., `D:\City Bookshop\`)
2. Double-click `compile.bat`
3. Wait for compilation to complete (you should see "Compilation successful")

**On macOS/Linux:**
1. Open Terminal
2. Navigate to installation directory: `cd /path/to/City\ Bookshop/`
3. Run: `chmod +x compile.sh` (make script executable)
4. Run: `./compile.sh`

#### Step 3: Launch the Application

**On Windows:**
- Double-click `run.bat`

**On macOS/Linux:**
1. Make script executable: `chmod +x run.sh`
2. Run: `./run.sh`

**On First Launch:**
- The system will automatically create default data files
- A `data/` folder will be created to store:
  - `users.dat` - User account information
  - `books.dat` - Book inventory data
  - `categories.dat` - Category information

[Insert Screenshot: Application Launch - Console Output showing "System initialized successfully!"]

---

### 3.2 Logging In

Upon launching the application, the Login Window will appear.

[Insert Screenshot: Login Window showing username and password fields, with "Login" button]

#### Login Process

1. **Enter Username**:
   - Type your assigned username in the "Username" field
   - Usernames are case-sensitive (e.g., "admin" ≠ "Admin")

2. **Enter Password**:
   - Type your password in the "Password" field
   - Password characters will be hidden for security

3. **Click "Login" Button**:
   - If credentials are correct, you will be redirected to your dashboard
   - If credentials are incorrect, an error message will appear

#### Login as Manager

**Default Manager Credentials:**
- **Username**: `admin`
- **Password**: `admin123`

**What Happens Next:**
- System validates your credentials
- You are redirected to the **Manager Dashboard**
- Full access to all management features is granted

[Insert Screenshot: Successful Manager Login showing Manager Dashboard]

#### Login as Cashier

**Default Cashier Credentials:**
- **Username**: `cashier`
- **Password**: `cash123`

**What Happens Next:**
- System validates your credentials
- You are redirected to the **Cashier Dashboard**
- Limited access (read-only) is granted

[Insert Screenshot: Successful Cashier Login showing Cashier Dashboard]

#### Login Error Messages

| Error Message | Cause | Solution |
|---------------|-------|----------|
| "Username cannot be null or empty" | No username entered | Enter a valid username |
| "Password cannot be null or empty" | No password entered | Enter your password |
| "Authentication failed for user: [username]" | Incorrect username or password | Verify credentials and try again |
| "Username must be at least 3 characters long" | Invalid username format | Check username with system administrator |

#### Security Tips

- **Do not share your password** with other staff members
- **Change default passwords** immediately after first login (if you are a Manager)
- **Log out** when you finish your session to prevent unauthorized access

---

## 4. Manager Functionalities

Managers have full access to all system features, including user management, inventory control, and category management.

### 4.1 Accessing the Manager Dashboard

After successful login as a Manager, you will see the **Manager Dashboard**.

[Insert Screenshot: Manager Dashboard showing main menu with buttons for "Create Account", "Add Book", "Manage Categories", "View All Books", etc.]

**Dashboard Components:**

- **Professional Navy Blue Header**: Modern (#2c3e50) global header visible across all tabs
- **Welcome Message**: Displays "Welcome, [Manager Name] (MANAGER)"
- **Summary Cards**: Real-time dashboard showing Total Books, Total Users, Total Categories
- **Navigation Tabs**: Books Management, Categories, Users
- **Global Logout Button**: Always accessible from the top-right corner of any tab - click to safely exit the system

---

### 4.2 Creating New User Accounts

Managers can create new Manager or Cashier accounts.

#### Step-by-Step Process

**Step 1: Access User Management**

1. From the Manager Dashboard, click **"Create Account"** or **"Manage Users"** button
2. The User Management window will open

[Insert Screenshot: User Management window with "Add New User" form]

**Step 2: Fill in User Information**

The following fields are **required**:

1. **User ID**:
   - System auto-generates the next available ID (e.g., "M002" for Manager, "C002" for Cashier)
   - You may use the suggested ID or enter a custom one

2. **Username** (Required):
   - Must be at least 3 characters long
   - Can only contain letters, numbers, and underscores
   - Example: `john_doe`, `manager2`, `cashier_morning`
   - **Error if invalid**: "Username must be at least 3 characters long" or "Username can only contain letters, numbers, and underscores"

3. **Password** (Required):
   - Must be at least 6 characters long
   - Example: `secure123`, `password2024`
   - **Error if invalid**: "Password must be at least 6 characters long"

4. **Full Name** (Required):
   - Enter the complete name of the staff member
   - Example: `John Doe`, `Jane Smith`

5. **Email Address** (Required):
   - Must be a valid email format
   - Example: `john@citybookshop.com`, `jane.smith@bookstore.com`
   - **Error if invalid**: "Invalid email format: [email]"

6. **User Type** (Required):
   - Select either **"MANAGER"** or **"CASHIER"** from dropdown
   - This determines access permissions

**Optional Fields** (depending on user type):

- **For Managers**:
  - **Department**: e.g., "Sales", "Inventory", "General"
  - **Years of Experience**: e.g., 5

- **For Cashiers**:
  - **Shift Time**: e.g., "Morning (8AM-2PM)", "Evening (2PM-10PM)"

**Step 3: Save the Account**

1. Review all entered information for accuracy
2. Click **"Add User"** or **"Create Account"** button
3. System validates all input fields

**Step 4: Confirmation**

**If Successful:**
- Message: "User added successfully: [username]"
- New user account is created and saved to `data/users.dat`
- User appears in the user list

[Insert Screenshot: Success message "User added successfully: john_doe"]

**If Unsuccessful:**
- Error message will appear explaining the issue
- Common errors:
  - "Username already exists: [username]" - Choose a different username
  - "User cannot be null" - Fill in all required fields
  - "Email cannot be null or empty" - Provide a valid email

#### Example: Creating a New Cashier Account

**Scenario**: You want to create an account for a new cashier named Sarah Johnson.

1. Click **"Create Account"** from Manager Dashboard
2. Enter the following information:
   - User ID: `C003` (auto-generated)
   - Username: `sarah_j`
   - Password: `cashier2024`
   - Full Name: `Sarah Johnson`
   - Email: `sarah.johnson@citybookshop.com`
   - User Type: Select **"CASHIER"**
   - Shift Time: `Morning (8AM-2PM)`
3. Click **"Add User"**
4. System displays: "User added successfully: sarah_j"
5. Sarah can now log in with username `sarah_j` and password `cashier2024`

---

### 4.3 Adding New Books

Managers can add new books to the inventory.

#### Step-by-Step Process

**Step 1: Access Book Management**

1. From the Manager Dashboard, click **"Add Book"** button
2. The Add New Book window will open

[Insert Screenshot: Add New Book form with all required fields]

**Step 2: Enter Book Information**

The following fields are **required**:

1. **Book ID**:
   - System auto-generates the next available ID (e.g., "B004", "B005")
   - You may use the suggested ID or enter a custom one
   - Example: `B010`, `B025`

2. **Title** (Required):
   - Enter the complete book title
   - Cannot be empty
   - Example: `The Great Gatsby`, `Introduction to Java Programming`
   - **Error if invalid**: "Title cannot be null or empty"

3. **Author** (Required):
   - Enter the author's name
   - Cannot be empty
   - Example: `F. Scott Fitzgerald`, `Herbert Schildt`
   - **Error if invalid**: "Author cannot be null or empty"

4. **Category** (Required):
   - Select a category from the dropdown menu OR enter manually
   - Common categories: Fiction, Non-Fiction, Science, Programming, History
   - Example: `Fiction`, `Programming`
   - **Error if invalid**: "Category cannot be null or empty"

5. **Price** (Required):
   - Enter the book price as a decimal number
   - Must be **zero or positive** (negative prices not allowed)
   - Example: `15.99`, `24.50`, `10.00`
   - **Error if invalid**: "Price cannot be negative. Provided: [value]"

6. **Stock Quantity** (Required):
   - Enter the number of copies available
   - Must be a **whole number** (integer)
   - Must be **zero or positive**
   - Example: `25`, `10`, `0` (out of stock but catalog entry)
   - **Error if invalid**: "Stock quantity cannot be negative. Provided: [value]"

**Optional Fields** (for detailed cataloging):

7. **ISBN** (Optional):
   - International Standard Book Number
   - Example: `978-0743273565`

8. **Publisher** (Optional):
   - Name of the publishing company
   - Example: `Scribner`, `O'Reilly Media`

9. **Year Published** (Optional):
   - Year the book was published
   - Must be between 1000 and current year + 1
   - Example: `2020`, `1925`
   - **Error if invalid**: "Year published must be between 1000 and [current year + 1]"

10. **Description** (Optional):
    - Brief description or summary of the book
    - Example: `A classic American novel set in the Jazz Age`

**Step 3: Save the Book**

1. Review all entered information
2. Click **"Add Book"** or **"Save"** button
3. System validates all input fields

**Step 4: Confirmation**

**If Successful:**
- Message: "Book added successfully: [book title]"
- Message: "Data is now safely stored in books.dat file"
- New book appears in inventory immediately

[Insert Screenshot: Success message "Book added successfully: Introduction to Python"]

**If Unsuccessful:**
- Error message will appear
- Common errors:
  - "Book with ID [ID] already exists" - Use a different Book ID
  - "Price cannot be negative" - Enter a valid positive price
  - "Title cannot be null or empty" - Enter a book title

#### Example: Adding a New Book

**Scenario**: You receive 20 copies of a new book titled "Python for Beginners".

1. Click **"Add Book"** from Manager Dashboard
2. Enter the following information:
   - Book ID: `B025` (auto-generated)
   - Title: `Python for Beginners`
   - Author: `Mark Lutz`
   - Category: `Programming`
   - Price: `39.99`
   - Stock Quantity: `20`
   - ISBN: `978-1491946008`
   - Publisher: `O'Reilly Media`
   - Year Published: `2023`
   - Description: `A comprehensive introduction to Python programming for beginners`
3. Click **"Add Book"**
4. System displays: "Book added successfully: Python for Beginners"
5. Book is now searchable in inventory

---

### 4.4 Managing Categories

Managers can create and manage book categories for better organization.

#### Step-by-Step Process

**Step 1: Access Category Management**

1. From the Manager Dashboard, click **"Manage Categories"** button
2. The Category Management window will open

[Insert Screenshot: Category Management window showing list of existing categories]

**Step 2: Add a New Category**

1. Click **"Add Category"** button
2. The Add New Category dialog appears

**Required Fields:**

1. **Category ID**:
   - System auto-generates (e.g., "CAT005")
   - Example: `CAT010`

2. **Category Name** (Required):
   - Enter the category name
   - Cannot be empty
   - Example: `Science Fiction`, `Business`, `Self-Help`
   - **Error if invalid**: "Category name cannot be null or empty"

3. **Description** (Optional):
   - Brief description of the category
   - Example: `Books about science and technology`

**Step 3: Save the Category**

1. Click **"Save Category"** button
2. System validates input

**Step 4: Confirmation**

**If Successful:**
- Message: "Category added successfully"
- New category appears in category list
- Category becomes available in book management dropdowns

[Insert Screenshot: Success message for category creation]

#### Viewing Category Statistics

The category list shows:
- Category ID
- Category Name
- Book Count (number of books in this category)

#### Example: Adding a "Programming" Category

1. Click **"Manage Categories"** → **"Add Category"**
2. Enter:
   - Category ID: `CAT006`
   - Category Name: `Programming`
   - Description: `Books about software development and programming languages`
3. Click **"Save Category"**
4. Category "Programming" is now available when adding new books

---

### 4.5 Editing Book Information

Managers can update details of existing books in the inventory.

#### Step-by-Step Process

**Step 1: Locate the Book**

1. From Manager Dashboard, click **"View All Books"** or **"Manage Books"**
2. Search for the book you want to edit:
   - Use the search bar to find by title, author, or ID
   - Or scroll through the book list

[Insert Screenshot: Book list with "Edit" button next to each book]

**Step 2: Open Edit Dialog**

1. Click the **"Edit"** button next to the desired book
2. The Edit Book window opens with current information pre-filled

**Step 3: Modify Information**

1. Update any of the following fields as needed:
   - Title
   - Author
   - Category
   - Price (must remain ≥ 0)
   - Stock Quantity (must remain ≥ 0)
   - ISBN
   - Publisher
   - Year Published
   - Description

2. **Note**: Book ID typically cannot be changed to maintain data integrity

**Step 4: Save Changes**

1. Click **"Update Book"** or **"Save Changes"** button
2. System validates updated information

**Step 5: Confirmation**

**If Successful:**
- Message: "Book updated successfully: [book title]"
- Changes are immediately reflected in inventory
- Data is automatically saved to `books.dat`

[Insert Screenshot: Success message "Book updated successfully: The Great Gatsby"]

**If Unsuccessful:**
- Error messages will indicate the problem
- Common errors:
  - "Price cannot be negative" - Correct the price
  - "Stock quantity cannot be negative" - Enter valid stock quantity

#### Example: Updating Stock Quantity

**Scenario**: You receive 15 more copies of "1984" (currently 5 in stock).

1. Search for book: `1984`
2. Click **"Edit"** button
3. Update **Stock Quantity** from `5` to `20` (5 + 15 = 20)
4. Click **"Update Book"**
5. System displays: "Book updated successfully: 1984"
6. Stock quantity is now 20

---

### 4.6 Deleting Books

Managers can remove books from the inventory.

#### Step-by-Step Process

**Step 1: Locate the Book**

1. From Manager Dashboard, click **"View All Books"** or **"Manage Books"**
2. Find the book you want to delete using search or scroll

**Step 2: Initiate Deletion**

1. Select the book from the list
2. Click **"Delete"** or **"Remove"** button
3. A confirmation dialog will appear

[Insert Screenshot: Confirmation dialog "Are you sure you want to delete this book?"]

**Step 3: Confirm Deletion**

1. Read the confirmation message carefully
2. Click **"Yes"** or **"Confirm"** to proceed
3. Or click **"No"** or **"Cancel"** to abort

**Step 4: Confirmation**

**If Successful:**
- Message: "Book deleted successfully: [book title]"
- Book is removed from inventory immediately
- Changes are saved to `books.dat`

**Warning**: Deleted books **cannot be recovered** unless you have a backup.

#### Example: Removing an Out-of-Print Book

**Scenario**: "Old Textbook 1990" is no longer available and needs to be removed.

1. Search for: `Old Textbook 1990`
2. Click **"Delete"** button
3. Confirmation dialog appears: "Are you sure you want to delete 'Old Textbook 1990'?"
4. Click **"Yes"**
5. System displays: "Book deleted successfully: Old Textbook 1990"
6. Book is removed from catalog

---

### 4.7 Managing User Accounts

Managers can view, edit, and delete user accounts.

#### Viewing All Users

1. From Manager Dashboard, click **"Manage Users"**
2. A list of all users (Managers and Cashiers) is displayed

[Insert Screenshot: User list showing usernames, full names, and user types]

#### Editing User Information

1. Select a user from the list
2. Click **"Edit User"** button
3. Modify fields such as:
   - Full Name
   - Email
   - Password (if allowed by system policy)
   - Department/Shift Time
4. Click **"Update User"**

#### Deleting User Accounts

1. Select a user from the list
2. Click **"Delete User"** button
3. Confirm deletion in the dialog
4. System displays: "User deleted successfully: [username]"

**Note**: You cannot delete your own account while logged in.

---

## 5. Cashier Functionalities

Cashiers have read-only access to book inventory and search features.

### 5.1 Accessing the Cashier Dashboard

After successful login as a Cashier, you will see the **Cashier Dashboard**.

[Insert Screenshot: Cashier Dashboard showing "View Books", "Search Books" options]

**Dashboard Components:**

- **Professional Navy Blue Header**: Same modern header as Manager with global consistency
- **Welcome Message**: Displays "Welcome, [Cashier Name] (CASHIER)"
- **View All Books Button**: Display complete book inventory
- **Real-time Search Interface**: Instant search with no Search button required
- **Global Logout Button**: Always accessible from the top-right corner - no need to navigate to specific screens

**Cashier Limitations:**

Cashiers **cannot**:
- Add new books
- Edit book information
- Delete books
- Create user accounts
- Modify categories

Cashiers **can**:
- View all books in inventory with modern flat UI and color-coded stock indicators
- Search books by multiple criteria with real-time filtering as you type
- Check stock availability instantly
- View book details in professional format

---

### 5.2 Viewing All Books

Cashiers can view the complete book inventory.

#### Step-by-Step Process

**Step 1: Access Book List**

1. From Cashier Dashboard, click **"View All Books"** button
2. The Book Inventory window opens

[Insert Screenshot: Book Inventory window showing table with columns: Book ID, Title, Author, Category, Price, Stock]

**Step 2: Browse Inventory**

The book list displays:
- **Book ID**: Unique identifier (e.g., B001, B002)
- **Title**: Book title
- **Author**: Author name
- **Category**: Book category
- **Price**: Selling price (formatted as currency)
- **Stock Quantity**: Number of copies available
- **Availability Status**: "In Stock" or "Out of Stock"

**Step 3: View Detailed Information**

1. Click on a book row to select it
2. Click **"View Details"** button (if available)
3. A detailed view shows additional information:
   - ISBN
   - Publisher
   - Year Published
   - Description

[Insert Screenshot: Book details dialog showing all fields]

**Step 4: Identify Stock Status**

Books are color-coded or labeled:
- **In Stock**: Stock quantity > 0 (displayed in green or with checkmark)
- **Out of Stock**: Stock quantity = 0 (displayed in red or with warning icon)

---

### 5.3 Searching for Books

Cashiers can search for books using **real-time filtering** - results appear instantly as you type, with no Search button required.

#### Real-time Search Feature

**How It Works:**
- As you type in the search field, the book table automatically filters to show matching results
- No need to click a Search button - filtering happens instantly with each keystroke
- **Smart auto-refresh**: Clearing the search field (backspacing to empty) automatically displays all books again

#### Search Options

The system provides **three search methods** using method overloading:

1. **Search by Title Only**
2. **Search by Title and Category**
3. **Search by Title and Price Range**

[Insert Screenshot: Search interface showing real-time filtering with search fields and dropdown for search type]

---

#### 5.3.1 Search by Title Only

Use this method to find all books matching a title keyword **with instant results as you type**.

**Step-by-Step Process:**

1. From Cashier Dashboard, navigate to the book inventory view
2. Select search type: **"Search by Title"** from the dropdown
3. **Start typing** in the **"Title"** field
   - Search is **case-insensitive** (e.g., "great" matches "The Great Gatsby")
   - Search is **partial match** (e.g., "Java" matches "Introduction to Java")
   - **Results appear instantly** as you type each character
4. **No Search button click required** - filtering happens automatically
5. To see all books again, simply **clear the search field** (backspace to empty)

**Example 1: Finding Books with "Python" in the Title**

1. Start typing: `P` → Table shows all books with "P" in title
2. Continue typing: `Py` → Table narrows to books with "Py"
3. Continue typing: `Python` → Results display all books containing "Python":
   - "Python for Beginners"
   - "Advanced Python Programming"
   - "Python Data Science Handbook"
4. **No button click needed** - results updated in real-time

[Insert Screenshot: Real-time search results showing multiple Python books appearing as user types]

**Example 2: Finding "Great" Books with Auto-Refresh**

1. Start typing: `Great` → Results filter to:
   - "The Great Gatsby"
   - "Great Expectations"
2. **To see all books again**: Backspace to clear the field → Table automatically refreshes to show all books

---

#### 5.3.2 Search by Title and Category

Use this method to narrow down results by combining title and category filters **with real-time updates**.

**Step-by-Step Process:**

1. Navigate to the book inventory view
2. Select search type: **"Search by Title and Category"** from dropdown
3. **Start typing** in the **"Title"** field - results filter instantly
4. Select a **Category** from dropdown menu
   - Categories: Fiction, Non-Fiction, Programming, Science, History, etc.
   - **Results update instantly** when category is selected
5. **No Search button required** - the table filters automatically based on both criteria

**Example: Finding Fiction Books with "Night" in the Title**

1. Select Category: `Fiction` → Table shows all Fiction books
2. Start typing in Title field: `Night` → Results filter in real-time to show only Fiction books containing "Night":
   - "A Night to Remember" (Fiction)
   - **Excludes**: "Good Night, Moon" (Children's) if category is different
3. **Smart behavior**: Clearing the title field shows all Fiction books; removing category filter shows all books with "Night"

[Insert Screenshot: Real-time search by Title and Category with results filtering as user types]

**Use Case**: Customer asks, "Do you have any programming books about Java?"
- Select Category: `Programming` → Instant filter to programming books
- Start typing Title: `Java` → Results narrow in real-time to show only programming books related to Java
- **No button clicks** - instant results!

---

#### 5.3.3 Search by Title and Price Range

Use this method to find books within a specific price range **with instant filtering**.

**Step-by-Step Process:**

1. Navigate to the book inventory view
2. Select search type: **"Search by Title and Price Range"** from dropdown
3. **Start typing** in the **"Title"** field - results filter instantly (or leave blank for all books)
4. Enter **Minimum Price** (e.g., `10.00`) and **Maximum Price** (e.g., `25.00`)
   - For price range searches, you **do** click a Search/Filter button to apply price range
   - This is because price validation requires both min and max values
5. **Smart clearing**: Clearing the title field shows all books in the price range; clearing price fields shows all books

**Example: Finding Books about "History" Priced Between $15 and $30**

1. Select search type: **"Search by Title and Price Range"**
2. Start typing Title: `History` → Results filter in real-time
3. Enter Min Price: `15.00`
4. Enter Max Price: `30.00`
5. Click **"Filter"** or **"Apply"** (price range requires confirmation)
6. Results display history books priced $15-$30:
   - "World History" - $19.99
   - "American History: A Survey" - $24.50
   - **Excludes**: "Brief History of Time" - $12.99 (too low)
   - **Excludes**: "Complete World History" - $45.00 (too high)

[Insert Screenshot: Price range search results showing books within specified range]

**Use Case**: Customer has a budget of $20 and wants books about "Science"
- Start typing Title: `Science` → Real-time filter shows all Science books
- Enter Min Price: `0`, Max Price: `20.00`, click Filter → Shows affordable Science books

**Input Validation:**
- Minimum price **cannot be negative**
  - Error: "Minimum price cannot be negative"
- Maximum price **must be ≥ minimum price**
  - Error: "Maximum price must be greater than or equal to minimum price"

---

#### Real-time Search Benefits

**Why Real-time Search is Better:**

1. **Instant Feedback**: See results update with every keystroke
2. **No Extra Clicks**: Save time by eliminating Search button clicks
3. **Error Detection**: Immediately see if a typo produces no results
4. **Smart Auto-Refresh**: Clearing search automatically shows all books - no stuck filters
5. **Faster Customer Service**: Respond to customer inquiries more quickly

**Example of Smart Auto-Refresh:**
- You search for "Python" → Table shows 5 Python books
- You backspace to clear the search completely → **Table automatically refreshes to show all books**
- **No need to click Refresh button** - system handles it intelligently

---

#### Search Best Practices for Cashiers

**Tips for Effective Real-time Searching:**

1. **Use Partial Keywords**: Instead of "Introduction to Java Programming", just start typing "Java" - results appear instantly
2. **Case Doesn't Matter**: "python" and "Python" produce the same real-time results
3. **Watch Results Update**: As you type, watch the table filter to confirm you're on the right track
4. **Adjust On-the-Fly**: If too few results, backspace to broaden; if too many, type more characters
5. **Clear to Reset**: Backspace to empty to see all books again - no manual refresh needed

**Common Search Scenarios:**

| Customer Request | Search Method | Real-time Action |
|------------------|---------------|------------------|
| "Do you have books by Stephen King?" | Title search | Type `King` - results appear instantly |
| "I need a programming book under $25" | Title + Price Range | Type `programming`, set price ≤ $25 |
| "Show me Fiction books" | Category filter | Select "Fiction" category - instant filter |
| "Books about Python between $20-$40" | Title + Price Range | Type `Python` (instant), set price $20-$40 |

---

**Important Note About Real-time Search:**

- **For Title and Category searches**: Results appear **instantly as you type** - no Search button
- **For Price Range searches**: After entering prices, you may need to click **"Filter"** or press **Enter** to apply
- **To return to full inventory**: Simply **clear the search field** by backspacing to empty - the table refreshes automatically

---

### 5.4 Checking Stock Availability

Cashiers can quickly verify if a book is in stock.

#### Step-by-Step Process

**Method 1: From Book List**

1. View All Books or perform a search
2. Check the **"Stock Quantity"** column
   - Numbers > 0 indicate availability
   - `0` or "Out of Stock" means unavailable

**Method 2: Stock Status Indicator**

Books display visual indicators:
- **Green checkmark** or "In Stock" label → Available
- **Red X** or "Out of Stock" label → Unavailable

[Insert Screenshot: Book list with stock status indicators]

**Method 3: Detailed View**

1. Select a book from the list
2. Click **"View Details"** (if available)
3. Stock information shows:
   - "Stock Quantity: 25 copies available"
   - "Status: In Stock"

#### Example Scenario

**Customer**: "Do you have 'The Great Gatsby' in stock?"

**Cashier Actions:**
1. Click **"Search Books"**
2. Enter Title: `Great Gatsby`
3. Click **"Search"**
4. Result shows:
   - **Title**: The Great Gatsby
   - **Author**: F. Scott Fitzgerald
   - **Price**: $15.99
   - **Stock**: 25 copies
   - **Status**: In Stock ✓

**Response**: "Yes, we have 25 copies in stock for $15.99 each."

---

## 6. Error Handling and Tips

### 6.1 Common Error Messages

The system provides helpful error messages to guide you when issues occur.

#### Authentication Errors

| Error Message | Meaning | Solution |
|---------------|---------|----------|
| "Username cannot be null or empty" | No username was entered | Enter your username |
| "Password cannot be null or empty" | No password was entered | Enter your password |
| "Authentication failed for user: [username]" | Wrong username or password | Verify credentials and retry |
| "Username must be at least 3 characters long" | Username too short | Use a longer username |

#### Book Management Errors

| Error Message | Meaning | Solution |
|---------------|---------|----------|
| "Title cannot be null or empty" | Book title was not entered | Enter a valid book title |
| "Price cannot be negative. Provided: [value]" | Negative price entered | Enter a price ≥ 0 (e.g., 15.99) |
| "Stock quantity cannot be negative. Provided: [value]" | Negative stock entered | Enter quantity ≥ 0 (e.g., 25) |
| "Book with ID [ID] already exists" | Duplicate Book ID | Use a different Book ID |
| "Book not found: [ID]" | Invalid Book ID for update/delete | Check Book ID and try again |

#### User Management Errors

| Error Message | Meaning | Solution |
|---------------|---------|----------|
| "Username already exists: [username]" | Username is taken | Choose a different username |
| "Invalid email format: [email]" | Email format is incorrect | Use format: name@domain.com |
| "Password must be at least 6 characters long" | Password too short | Use 6+ character password |
| "Username can only contain letters, numbers, and underscores" | Invalid characters in username | Use only a-z, A-Z, 0-9, _ |

#### Search Errors

| Error Message | Meaning | Solution |
|---------------|---------|----------|
| "Search title cannot be null or empty" | No search term entered | Enter a title keyword |
| "Search category cannot be null or empty" | No category selected | Select a category from dropdown |
| "Minimum price cannot be negative" | Negative min price | Enter price ≥ 0 |
| "Maximum price must be greater than or equal to minimum price" | Max < Min | Ensure Max Price ≥ Min Price |

#### File Handling Errors

| Error Message | Meaning | Solution |
|---------------|---------|----------|
| "CRITICAL: Error saving books to file!" | File system issue | Check disk space and permissions |
| "Books file not found. This may be the first run." | Data file missing (normal on first launch) | System will create default data |
| "Failed to save book to storage" | Write operation failed | Close other programs using the file |

---

### 6.2 Input Validation Guidelines

Follow these guidelines to avoid input errors:

#### Numeric Fields

**Price Field:**
- ✅ Valid: `15.99`, `100`, `0.99`, `1000.50`
- ❌ Invalid: `-5.99` (negative), `abc` (text), `$15.99` (currency symbol)

**Stock Quantity:**
- ✅ Valid: `25`, `100`, `0` (out of stock catalog entry)
- ❌ Invalid: `-10` (negative), `25.5` (decimal), `twenty` (text)

**Year Published:**
- ✅ Valid: `2023`, `1950`, `1000`, `2027` (current year + 1)
- ❌ Invalid: `999` (too old), `3000` (too far future), `202` (incomplete)

#### Text Fields

**Title/Author:**
- ✅ Valid: `The Great Gatsby`, `George Orwell`, `1984` (title)
- ❌ Invalid: `` (empty), `   ` (only spaces)

**Username:**
- ✅ Valid: `john_doe`, `manager2`, `cashier_AM`, `admin`
- ❌ Invalid: `ab` (too short), `john-doe` (hyphen not allowed), `john doe` (space not allowed)

**Email:**
- ✅ Valid: `john@example.com`, `manager.smith@bookshop.co.uk`, `admin@store.org`
- ❌ Invalid: `john@` (incomplete), `@example.com` (no username), `johnatexample.com` (missing @)

**Password:**
- ✅ Valid: `admin123`, `secure2024`, `MyPass!`, `password` (6+ chars)
- ❌ Invalid: `pass` (too short), `abc12` (too short)

---

### 6.3 Best Practices

#### For All Users

1. **Data Entry:**
   - Double-check numeric values before saving
   - Use copy-paste for ISBNs to avoid typos
   - Verify email addresses are correctly formatted

2. **Security:**
   - Always log out when finished
   - Don't share login credentials
   - Report suspicious activity to system administrator

3. **Efficiency:**
   - Use search features instead of scrolling through long lists
   - Bookmark frequently accessed functions (if available)
   - Keep inventory data up-to-date

#### For Managers

1. **User Management:**
   - Create strong passwords for new accounts
   - Delete inactive accounts to maintain security
   - Assign appropriate roles (Manager vs. Cashier)

2. **Inventory Management:**
   - Update stock quantities immediately after receiving shipments
   - Remove discontinued books to keep catalog clean
   - Use consistent category naming (e.g., "Non-Fiction" not "Nonfiction")

3. **Data Backup:**
   - Periodically back up the `data/` folder
   - Store backups in a secure location
   - Test backup restoration process

#### For Cashiers

1. **Customer Service:**
   - Verify stock availability before confirming orders
   - Use multiple search criteria for precise results
   - Provide accurate price information to customers

2. **Search Efficiency:**
   - Use category filters to narrow results
   - Try different keywords if initial search fails
   - Use price range for budget-conscious customers

---

## 7. Troubleshooting

### 7.1 Application Won't Start

**Symptom**: Double-clicking `run.bat` does nothing or shows error.

**Possible Causes & Solutions:**

1. **Java Not Installed:**
   - Open Command Prompt
   - Type: `java -version`
   - If error appears, install Java JRE 17 from [https://www.oracle.com/java/technologies/downloads/](https://www.oracle.com/java/technologies/downloads/)

2. **Application Not Compiled:**
   - Run `compile.bat` first
   - Wait for "Compilation successful" message
   - Then run `run.bat`

3. **Path Issues:**
   - Ensure you're in the correct directory (e.g., `D:\City Bookshop\`)
   - Verify files `run.bat` and `compile.bat` exist in the directory

---

### 7.2 Cannot Log In

**Symptom**: "Authentication failed" message appears.

**Solutions:**

1. **Verify Credentials:**
   - Check username is correct (case-sensitive)
   - Check password is correct
   - Default credentials:
     - Manager: `admin` / `admin123`
     - Cashier: `cashier` / `cash123`

2. **User Account Doesn't Exist:**
   - Contact your system administrator
   - Ask them to create an account for you

3. **Data Files Corrupted:**
   - If no users can log in, `data/users.dat` may be corrupted
   - Delete `data/` folder and restart application to recreate default data

---

### 7.3 Error: "Book with ID [ID] already exists"

**Symptom**: Cannot add book because ID is taken.

**Solution:**

1. Use the system's auto-generated Book ID suggestion
2. Or manually choose a different Book ID (e.g., if B010 exists, use B011)
3. Check existing books to avoid conflicts

---

### 7.4 Search Returns No Results

**Symptom**: No books found when searching.

**Solutions:**

1. **Check Spelling:**
   - Ensure search term is spelled correctly
   - Try partial keywords (e.g., "Prog" instead of "Programming")

2. **Broaden Search:**
   - Remove category filter
   - Widen price range
   - Use more general keywords

3. **Verify Book Exists:**
   - Use "View All Books" to check inventory
   - Book may have been deleted or never added

---

### 7.5 Cannot Save Data

**Symptom**: Error message: "Failed to save book to storage"

**Solutions:**

1. **Check Disk Space:**
   - Ensure hard drive has available space
   - Free up space if needed

2. **Check File Permissions:**
   - Verify you have write permissions to the `data/` folder
   - On Windows, right-click folder → Properties → Security

3. **File in Use:**
   - Close any programs that may be accessing `.dat` files
   - Don't open `.dat` files in text editors while application is running

4. **Antivirus Interference:**
   - Some antivirus software blocks file writes
   - Temporarily disable or add exception for City Bookshop folder

---

### 7.6 Screen Display Issues

**Symptom**: UI looks cut off or buttons are hidden.

**Solutions:**

1. **Increase Window Size:**
   - Maximize the window
   - Or manually resize by dragging window edges

2. **Check Screen Resolution:**
   - Minimum resolution: 1024x768
   - Increase monitor resolution in Windows Display Settings

3. **Adjust DPI Scaling (Windows):**
   - Right-click desktop → Display settings
   - Set scaling to 100% for best compatibility

---

## 8. Frequently Asked Questions (FAQ)

### 8.1 General Questions

**Q1: Can I use this system on macOS or Linux?**

**A:** Yes, the system is cross-platform. As long as you have Java installed, it will run on Windows, macOS, and Linux.

---

**Q2: How many books can the system handle?**

**A:** The system can handle thousands of books efficiently. Performance depends on your computer's RAM and processor.

---

**Q3: Is my data backed up automatically?**

**A:** No, the system does not perform automatic backups. Managers should manually back up the `data/` folder regularly.

---

**Q4: Can two users log in simultaneously?**

**A:** The current version supports single-user mode. Only one user can be logged in at a time on the same computer.

---

### 8.2 Manager Questions

**Q5: How do I change my own password?**

**A:** Currently, passwords can be changed through the "Edit User" function:
1. Go to "Manage Users"
2. Find your account
3. Click "Edit"
4. Update password field
5. Save changes

---

**Q6: Can I delete the default admin account?**

**A:** It's not recommended to delete the default admin account. If you must delete it, ensure another Manager account exists first to maintain system access.

---

**Q7: What happens if I delete a book by mistake?**

**A:** Deleted books cannot be recovered unless you have a backup of the `data/books.dat` file. Always confirm deletion carefully. Best practice: Back up data regularly.

---

**Q8: Can I import books from a CSV or Excel file?**

**A:** The current version requires manual entry. Bulk import features may be added in future updates.

---

### 8.3 Cashier Questions

**Q9: Why can't I add or edit books?**

**A:** Cashier accounts have read-only permissions for security. Only Managers can add, edit, or delete books. Contact your manager if inventory needs updating.

---

**Q10: How do I know if a book will be restocked?**

**A:** The system shows current stock only. For restocking information, check with your manager or consult restocking schedules maintained outside the system.

---

**Q11: Can I search by ISBN?**

**A:** The current search functions focus on Title, Category, and Price. To find a book by ISBN, ask your manager to perform a custom search or use "View All Books" and manually scan the list.

---

### 8.4 Technical Questions

**Q12: Where is my data stored?**

**A:** All data is stored in the `data/` folder within the application directory:
- `data/users.dat` - User accounts
- `data/books.dat` - Book inventory
- `data/categories.dat` - Categories

---

**Q13: Can I move the application to another computer?**

**A:** Yes. Copy the entire application folder (including `data/` folder) to the new computer. Ensure Java is installed on the new computer.

---

**Q14: What format are the data files?**

**A:** Data files use Java serialization format (`.dat`). They are binary files and should not be edited manually. Always use the application interface.

---

**Q15: How do I restore a backup?**

**A:**
1. Close the City Bookshop application
2. Navigate to the `data/` folder
3. Replace current `.dat` files with backup files
4. Restart the application

---

## 9. Appendix

### 9.1 Default Login Credentials

Upon first installation, the system creates default accounts:

| Role | Username | Password | Notes |
|------|----------|----------|-------|
| **Manager** | `admin` | `admin123` | Full system access. Change password after first login. |
| **Cashier** | `cashier` | `cash123` | Read-only access. Change password after first login. |

**Security Recommendation**: Change default passwords immediately after deployment.

---

### 9.2 Data Storage Location

All persistent data is stored in the `data/` folder:

```
D:\City Bookshop\
└── data\
    ├── users.dat          (User accounts)
    ├── books.dat          (Book inventory)
    └── categories.dat     (Category information)
```

**Backup Instructions:**

1. Close the application
2. Copy the entire `data/` folder to a secure location (external drive, cloud storage)
3. Label backup with date (e.g., `bookshop_backup_2026-02-09`)
4. Test backup periodically by restoring to a test environment

**Recommended Backup Frequency:**
- **Daily**: For active bookshops with frequent updates
- **Weekly**: For moderate usage
- **Monthly**: For small catalogs with infrequent changes

---

### 9.3 Support Information

**For Technical Issues:**

1. **Check This Manual**: Review the Troubleshooting section (Section 7)
2. **Check System Logs**: Review console output for error messages
3. **Contact IT Support**: Provide error messages and steps to reproduce the issue

**System Administrator Contact:**
- **Email**: [admin@citybookshop.com](mailto:admin@citybookshop.com)
- **Phone**: [Insert phone number]

**For Reporting Bugs or Feature Requests:**
- Document the issue with:
  - Steps to reproduce
  - Expected behavior
  - Actual behavior
  - Screenshots (if applicable)
- Submit to system administrator or development team

---

### 9.4 File Manifest

**Required Files for System Operation:**

| File/Folder | Purpose | Required? |
|-------------|---------|-----------|
| `src/` | Source code | Yes |
| `bin/` | Compiled classes | Yes (after compilation) |
| `data/` | Data storage | Yes (created automatically) |
| `compile.bat` / `compile.sh` | Compilation script | Yes |
| `run.bat` / `run.sh` | Execution script | Yes |
| `Task1_Report.md` | Technical documentation | No (reference) |
| `Task2_UserManual.md` | This user manual | No (reference) |
| `PRODUCTION_READY_GUIDE.md` | Development guide | No (reference) |
| `REFACTORING_SUMMARY.md` | Summary report | No (reference) |

---

### 9.5 System Permissions Reference

**Manager Permissions:**

| Action | Allowed? |
|--------|----------|
| View Books | ✅ Yes |
| Search Books | ✅ Yes |
| Add Books | ✅ Yes |
| Edit Books | ✅ Yes |
| Delete Books | ✅ Yes |
| Create User Accounts | ✅ Yes |
| Edit User Accounts | ✅ Yes |
| Delete User Accounts | ✅ Yes |
| Manage Categories | ✅ Yes |

**Cashier Permissions:**

| Action | Allowed? |
|--------|----------|
| View Books | ✅ Yes |
| Search Books | ✅ Yes |
| Add Books | ❌ No |
| Edit Books | ❌ No |
| Delete Books | ❌ No |
| Create User Accounts | ❌ No |
| Edit User Accounts | ❌ No |
| Delete User Accounts | ❌ No |
| Manage Categories | ❌ No (View only) |

---

### 9.6 Glossary

**Book ID**: Unique identifier assigned to each book (e.g., B001, B010)

**Category**: Classification of books by genre or subject (e.g., Fiction, Programming)

**Cashier**: User role with read-only access to inventory

**CRUD**: Create, Read, Update, Delete - basic operations for data management

**Dashboard**: Main interface after login showing available features

**ISBN**: International Standard Book Number - unique book identifier

**Manager**: User role with full administrative access

**RBAC**: Role-Based Access Control - permission system based on user type

**Stock Quantity**: Number of copies available in inventory

**User ID**: Unique identifier for user accounts (e.g., M001 for Manager, C001 for Cashier)

---

### 9.7 Version History

| Version | Release Date | Changes |
|---------|--------------|---------|
| **2.0** | February 2026 | Production-ready release with full OOP implementation, RBAC, comprehensive error handling, and input validation |
| **1.0** | Initial Release | Basic functionality with user authentication and book management |

---

### 9.8 Acknowledgments

This system was developed using:
- **Programming Language**: Java SE 17
- **User Interface**: Java Swing
- **Data Persistence**: Java Serialization
- **Design Pattern**: Model-View-Controller (MVC)

**Development Team**: City Bookshop Development Team
**Documentation**: February 2026

---

**END OF USER MANUAL**

---

## Quick Reference Card

### Login Credentials (Default)

- **Manager**: `admin` / `admin123`
- **Cashier**: `cashier` / `cash123`

### Starting the Application

**Windows**: Double-click `run.bat`
**macOS/Linux**: Run `./run.sh`

### Common Tasks

| Task | Manager | Cashier |
|------|---------|---------|
| Add Book | Dashboard → "Add Book" | Not available |
| Search Book | Dashboard → "Search Books" → Enter criteria | Dashboard → "Search Books" |
| View Inventory | Dashboard → "View All Books" | Dashboard → "View All Books" |
| Create Account | Dashboard → "Create Account" | Not available |

### Emergency Contact

**System Administrator Email**: [admin@citybookshop.com](mailto:admin@citybookshop.com)

---

**For additional assistance, refer to Section 7 (Troubleshooting) or Section 8 (FAQ).**
