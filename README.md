# 📚 City Bookshop Management System

> A modern, production-ready desktop application for comprehensive bookshop inventory and user management built with Java and OOP principles.

[![Java](https://img.shields.io/badge/Java-17%2B-orange?style=flat&logo=java)](https://www.oracle.com/java/)
[![License](https://img.shields.io/badge/License-Academic-blue.svg)](LICENSE)
[![Build](https://img.shields.io/badge/Build-Passing-brightgreen.svg)](https://github.com)
[![Code Quality](https://img.shields.io/badge/Code%20Quality-A+-success.svg)](https://github.com)

---

## 🎯 Overview

**City Bookshop Management System** is a full-featured desktop application designed to streamline bookshop operations through intelligent inventory management, role-based access control, and advanced search capabilities. Built entirely with Java SE 17 and following object-oriented design principles, this system demonstrates enterprise-level software architecture in a real-world business context.

### ✨ Key Features

- 🔐 **Role-Based Access Control (RBAC)** - Separate permissions for Managers and Cashiers with secure authentication
- 📦 **Advanced Inventory Management** - Complete CRUD operations for books, categories, and user accounts
- 🔍 **Polymorphic Search System** - Search by title, category, price range with real-time filtering (method overloading)
- 💾 **Persistent Data Storage** - Automatic save/load with Java Serialization - no data loss across sessions
- ✅ **Comprehensive Input Validation** - Regex patterns, range checks, and business rule enforcement
- 🛡️ **Error Resilience** - Graceful error handling with try-catch blocks throughout the application
- 📊 **Real-time Stock Tracking** - Instant inventory updates with low-stock alerts and availability indicators
- 🎨 **Modern Flat UI Design** - Professional Navy Blue (#2c3e50) header with summary cards and responsive layout
- ⚡ **Real-time Search** - Instant search results as you type with smart auto-refresh on clear
- 📈 **Dashboard Summary Cards** - At-a-glance metrics for Total Books, Users, and Categories (Manager only)

---

## 🚀 Quick Start

### Prerequisites

Ensure you have the following installed:

- **Java Development Kit (JDK) 17 or later**
  - Check version: `java -version`
  - Download: [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://adoptium.net/)

### Installation

1. **Clone the repository**

   ```bash
   git clone https://github.com/yourusername/city-bookshop.git
   cd city-bookshop
   ```

2. **Compile the application**

   **Windows:**
   ```cmd
   compile.bat
   ```

   **macOS/Linux:**
   ```bash
   chmod +x compile.sh
   ./compile.sh
   ```

3. **Run the application**

   **Windows:**
   ```cmd
   run.bat
   ```

   **macOS/Linux:**
   ```bash
   chmod +x run.sh
   ./run.sh
   ```

### 🔑 Default Login Credentials

On first launch, the system creates default accounts:

| Role     | Username  | Password   | Access Level    |
|----------|-----------|------------|-----------------|
| **Manager** | `admin`   | `admin123` | Full access (CRUD operations) |
| **Cashier** | `cashier` | `cash123`  | Read-only access |

⚠️ **Security Note:** Change default passwords immediately after deployment.

---

## 📸 Screenshots

### Login Interface
![Login Screen](docs/screenshots/login-screen.png)
*Secure authentication with role-based redirection*

### Manager Dashboard
![Manager Dashboard](docs/screenshots/manager-dashboard.png)
*Full administrative control - manage books, users, and categories*

### Book Inventory Management
![Add Book Form](docs/screenshots/add-book-form.png)
*Comprehensive book cataloging with validation*

### Advanced Real-time Search Functionality
![Search Results](docs/screenshots/search-results.png)
*Real-time polymorphic search - instant filtering as you type, no Search button required*

### Cashier Dashboard
![Cashier Dashboard](docs/screenshots/cashier-dashboard.png)
*Streamlined view-only interface for sales staff*

---

## 🏗️ Architecture & Design

### Object-Oriented Programming Principles

This system is built on solid OOP foundations:

#### 1️⃣ **Encapsulation**
- All model fields are `private` with controlled access through validated getters/setters
- Example: Price validation prevents negative values, email validation uses regex patterns

```java
public void setPrice(double price) {
    if (price < 0) {
        throw new IllegalArgumentException("Price cannot be negative");
    }
    this.price = price;
}
```

#### 2️⃣ **Inheritance**
- Abstract `User` class extended by `Manager` and `Cashier`
- Common attributes (userId, username, password) inherited; role-specific behavior overridden

```java
public abstract class User {
    private String userId, username, password, email;
    public abstract void displayRole();
    public abstract boolean hasPermission(String permission);
}

public class Manager extends User {
    @Override
    public boolean hasPermission(String permission) {
        return true; // Manager has all permissions
    }
}
```

#### 3️⃣ **Abstraction**
- Abstract methods enforce contracts: all users must implement `displayRole()` and `hasPermission()`
- Hides complexity while exposing essential functionality

#### 4️⃣ **Polymorphism**

**Compile-time (Method Overloading):**
```java
// Three searchBook() methods with different signatures
public List<Book> searchBook(String title) { ... }
public List<Book> searchBook(String title, String category) { ... }
public List<Book> searchBook(String title, double minPrice, double maxPrice) { ... }
```

**Runtime (Method Overriding):**
```java
Manager manager = new Manager(...);
Cashier cashier = new Cashier(...);

// Same method call, different behavior
manager.hasPermission("add_books");  // → true
cashier.hasPermission("add_books");  // → false
```

### Design Patterns

- **Model-View-Controller (MVC)** - Separation of concerns between UI, business logic, and data
- **Service Layer Pattern** - Business logic isolated in dedicated service classes
- **Data Access Object (DAO)** - FileHandler provides persistence abstraction

---

## 🛠️ Technology Stack

| Component | Technology | Purpose |
|-----------|-----------|---------|
| **Language** | Java SE 17 | Core application logic |
| **GUI Framework** | Java Swing | Desktop user interface |
| **Persistence** | Java Serialization | File-based data storage (.dat files) |
| **Architecture** | MVC Pattern | Separation of concerns |
| **Validation** | Regex + Custom Logic | Input validation and business rules |
| **Build Tool** | Batch/Shell Scripts | Compilation and execution automation |

---

## 📂 Project Structure

```
City-Bookshop/
│
├── 📁 src/                          # Source code
│   ├── 📁 main/
│   │   └── CityBookshopApp.java    # Application entry point
│   ├── 📁 model/                    # Data models (entities)
│   │   ├── Book.java               # Book entity with validation
│   │   ├── User.java               # Abstract user base class
│   │   ├── Manager.java            # Manager role implementation
│   │   ├── Cashier.java            # Cashier role implementation
│   │   └── Category.java           # Category entity
│   ├── 📁 service/                  # Business logic layer
│   │   ├── BookService.java        # Book operations + RBAC + method overloading
│   │   ├── UserService.java        # User management + authentication
│   │   └── CategoryService.java    # Category operations
│   ├── 📁 ui/                       # User interface
│   │   ├── LoginWindow.java        # Authentication screen
│   │   ├── ManagerDashboard.java   # Manager operations UI
│   │   └── CashierDashboard.java   # Cashier operations UI
│   └── 📁 util/
│       └── FileHandler.java        # Data persistence (serialization)
│
├── 📁 bin/                          # Compiled bytecode (.class files)
├── 📁 data/                         # Persistent data files
│   ├── users.dat                   # User accounts (serialized)
│   ├── books.dat                   # Book inventory (serialized)
│   └── categories.dat              # Categories (serialized)
│
├── 📁 docs/                         # Documentation
│   ├── Task1_Report.md             # Technical implementation report
│   ├── Task2_UserManual.md         # End-user guide
│   ├── PRODUCTION_READY_GUIDE.md   # Development documentation
│   └── REFACTORING_SUMMARY.md      # Changelog and improvements
│
├── compile.bat / compile.sh        # Compilation scripts
├── run.bat / run.sh                # Execution scripts
├── README.md                       # This file
└── LICENSE                         # Academic license
```

---

## 📖 Documentation

Comprehensive documentation is available in the `docs/` folder:

- **[Technical Report](Task1_Report.md)** - In-depth OOP implementation analysis (3000+ lines)
- **[User Manual](Task2_UserManual.md)** - Complete end-user guide with step-by-step instructions
- **[Production Ready Guide](PRODUCTION_READY_GUIDE.md)** - Evidence of all OOP concepts and features
- **[Refactoring Summary](REFACTORING_SUMMARY.md)** - System improvements and feature checklist

---

## 🎯 Core Functionalities

### Manager Capabilities

✅ **Dashboard Summary**
- Real-time summary cards showing Total Books, Total Users, Total Categories
- Professional Navy Blue (#2c3e50) global header visible across all tabs
- Instant logout access from any screen

✅ **User Management**
- Create new Manager and Cashier accounts
- Update user information (name, email, password)
- Delete user accounts (with confirmation)
- View all system users

✅ **Inventory Control**
- Add new books with comprehensive metadata (ISBN, publisher, year, description)
- Edit book details (price, stock, category, etc.)
- Delete books from inventory
- Real-time stock level monitoring with low-stock alerts (color-coded warnings)

✅ **Category Management**
- Create and organize book categories
- View category statistics (book count per category)
- Delete unused categories

✅ **Advanced Real-time Search**
- Search as you type - instant results without clicking Search button
- Search by title (partial match, case-insensitive)
- Search by title + category filter
- Search by title + price range ($min to $max)
- Smart search logic: clearing search field automatically refreshes all books

### Cashier Capabilities

✅ **Read-Only Inventory Access with Modern UI**
- View complete book catalog with modern flat design
- Real-time search with instant filtering as you type
- Check stock availability with color-coded indicators
- View detailed book information (ISBN, publisher, description)
- Professional Navy Blue header with instant logout access

✅ **Advanced Real-time Search**
- Search as you type - no Search button required
- Smart auto-refresh when clearing search field
- Search by title, category, or price range
- Instant results and filtering

🚫 **Restricted Operations**
- Cannot add, edit, or delete books
- Cannot manage user accounts
- Cannot create or delete categories

---

## 🔒 Security Features

- **Password Protection** - Minimum 6 characters, stored securely
- **Username Validation** - Regex pattern enforcement (alphanumeric + underscore only)
- **Email Validation** - Standard email format checking
- **Role-Based Access Control** - Permission checks before every sensitive operation
- **Security Exceptions** - Unauthorized actions throw `SecurityException`

```java
if (!user.hasPermission("add_books")) {
    throw new SecurityException("User does not have permission to add books");
}
```

---

## ⚙️ Configuration

### Data Files Location

All data is stored in the `data/` folder:
- `users.dat` - User account information
- `books.dat` - Book inventory
- `categories.dat` - Category definitions

### Backup Recommendations

1. **Daily Backups** - For active bookshops with frequent updates
2. **Weekly Backups** - For moderate usage environments
3. **Monthly Backups** - For cataloging-only scenarios

**Backup Command:**
```bash
# Copy entire data folder to backup location
cp -r data/ backup/bookshop_backup_$(date +%Y%m%d)/
```

---

## 🧪 Testing the Application

### Manual Test Cases

1. **Authentication Test**
   - Login with incorrect credentials → Should show error
   - Login with Manager credentials → Should access Manager Dashboard
   - Login with Cashier credentials → Should access Cashier Dashboard (limited features)

2. **Input Validation Test**
   - Try adding book with negative price → Should reject with error message
   - Try creating user with short password (<6 chars) → Should reject
   - Try entering invalid email format → Should reject

3. **Role-Based Access Test**
   - Login as Cashier
   - Try to add a book → Should be blocked (no "Add Book" button visible)
   - Login as Manager
   - Try to add a book → Should succeed

4. **Search Functionality Test**
   - Search by title: `"Java"` → Should return all books with "Java" in title
   - Search by title + category: `"Python"` + `"Programming"` → Should return only programming books
   - Search by price range: $10 to $30 → Should return books in that range

5. **Data Persistence Test**
   - Add a new book → Close application → Reopen → Book should still exist

---

## 🤝 Contributing

This is an academic project, but suggestions and feedback are welcome!

If you find bugs or have feature suggestions:
1. Open an issue describing the problem
2. Provide steps to reproduce (if applicable)
3. Include error messages or screenshots

---

## 📜 License

This project is developed for **academic purposes** as part of a university Object-Oriented Programming course.

**Academic License** - This software is provided for educational and demonstration purposes. See [LICENSE](LICENSE) for details.

---

## 🙏 Acknowledgments

- **Java Documentation** - [Oracle Java Tutorials](https://docs.oracle.com/javase/tutorial/)
- **Design Patterns** - Gang of Four (GoF) Design Patterns
- **OOP Principles** - Robert C. Martin's Clean Architecture

---

## 📊 System Requirements

| Component | Minimum | Recommended |
|-----------|---------|-------------|
| **OS** | Windows 7, macOS 10.10, Linux (GUI) | Windows 10+, macOS 12+, Ubuntu 20.04+ |
| **Java** | JDK 8 | JDK 17 |
| **RAM** | 512 MB | 1 GB |
| **Disk Space** | 50 MB | 100 MB |
| **Display** | 1024x768 | 1920x1080 |

---

## 🐛 Known Issues

- None currently reported

---

## 📬 Contact & Support

**Developer**: City Bookshop Development Team
**Email**: admin@citybookshop.com
**Documentation**: See `docs/` folder for detailed guides

---

## 🗺️ Roadmap

Future enhancements under consideration:

- [ ] Database integration (MySQL/PostgreSQL) for scalability
- [ ] Multi-user concurrent access support
- [ ] Sales reporting and analytics dashboard
- [ ] Export to Excel/CSV functionality
- [ ] Barcode scanner integration
- [ ] Low-stock alerts and automatic reorder suggestions
- [ ] Customer management module
- [ ] RESTful API for third-party integrations

---

<div align="center">

**⭐ If you find this project useful, please consider giving it a star! ⭐**

Made with ☕ and Java | © 2026 City Bookshop Management System

</div>
