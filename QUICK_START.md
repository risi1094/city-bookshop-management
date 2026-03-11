# City Bookshop Management System - Compilation Guide

## Prerequisites

- **Java JDK 8 or higher** (includes Swing - no external dependencies needed)
- Verify: `java -version` and `javac -version`

## Quick Start (Windows)

### Method 1: Using Batch Scripts (Easiest)

**For PowerShell (recommended):**
```powershell
.\compile.bat
.\run.bat
```

**For Command Prompt (CMD):**
```cmd
compile.bat
run.bat
```

**Note:** PowerShell requires the `.\` prefix to run batch files in the current directory.

### Method 2: Manual Commands

1. **Navigate to project:**
   ```cmd
   cd "D:\City Bookshop"
   ```

2. **Compile all source files:**
   ```cmd
   cd src
   javac -d ..\bin -encoding UTF-8 main\*.java model\*.java service\*.java util\*.java ui\*.java
   ```

3. **Run the application:**
   ```cmd
   cd ..
   java -cp bin main.CityBookshopApp
   ```

## Quick Start (Linux/Mac)

1. **Navigate to project:**
   ```bash
   cd "/path/to/City Bookshop"
   ```

2. **Compile:**
   ```bash
   cd src
   javac -d ../bin -encoding UTF-8 main/*.java model/*.java service/*.java util/*.java ui/*.java
   ```

3. **Run:**
   ```bash
   cd ..
   java -cp bin main.CityBookshopApp
   ```

## Default Login Credentials

**Manager Account:**
- Username: `admin`
- Password: `admin123`
- Access: Full system access (add/edit/delete books, manage categories, create users)

**Cashier Account:**
- Username: `cashier`
- Password: `cash123`
- Access: View and search books only

## Project Structure

```
City Bookshop/
├── src/
│   ├── main/
│   │   └── CityBookshopApp.java    (Entry point)
│   ├── model/
│   │   ├── User.java               (Abstract base class)
│   │   ├── Manager.java            (Manager user type)
│   │   ├── Cashier.java            (Cashier user type)
│   │   ├── Book.java               (Book entity)
│   │   └── Category.java           (Category entity)
│   ├── service/
│   │   ├── UserService.java        (User management)
│   │   ├── BookService.java        (Book operations)
│   │   └── CategoryService.java    (Category management)
│   ├── util/
│   │   └── FileHandler.java        (File I/O operations)
│   └── ui/
│       ├── LoginWindow.java        (Login interface)
│       ├── CashierDashboard.java   (Cashier UI)
│       └── ManagerDashboard.java   (Manager UI)
├── bin/                             (Compiled classes)
├── data/                            (Data files - auto-created)
├── compile.bat                      (Compilation script)
└── run.bat                          (Execution script)
```

## Troubleshooting

### Compilation Errors

**Error: "javac is not recognized"**
- Solution: Add JDK bin directory to your system PATH
- Or use full path: `"C:\Program Files\Java\jdk-xx\bin\javac"`

**Error: "encoding UTF-8 not supported"**
- Solution: Remove `-encoding UTF-8` from the compile command

**Error: "cannot find symbol"**
- Solution: Ensure all .java files are in correct directories
- Delete bin folder and recompile

### Runtime Errors

**Error: "Could not find or load main class"**
- Solution: Run from project root directory (not src/)
- Use: `java -cp bin main.CityBookshopApp`

**Application doesn't start:**
- Check if bin folder contains compiled .class files
- Verify you're running the command from the project root
- Check console output for error messages

### Data Persistence

- Data is stored in `data/` folder using Java serialization
- Files: `users.dat`, `books.dat`, `categories.dat`
- To reset data: Delete the data folder and restart the application
- Default data will be recreated automatically

## Features

### Cashier Features:
- View all books in inventory
- Search books by title, category, or price range
- View detailed book information
- Logout

### Manager Features (all Cashier features plus):
- Add new books to inventory
- Edit existing book details
- Delete books from inventory
- Add new categories
- Create new user accounts (Cashier or Manager)
- Full system administration

## OOP Concepts Demonstrated

1. **Encapsulation**: Private fields with public getters/setters in all model classes
2. **Inheritance**: Cashier and Manager extend User abstract class
3. **Abstraction**: Abstract User class with abstract methods
4. **Polymorphism**: Different behavior of displayRole() and hasPermission() methods
5. **File I/O**: Serialization-based data persistence

## System Requirements

- **OS**: Windows, Linux, or macOS
- **RAM**: Minimum 256 MB
- **Disk Space**: 50 MB
- **Display**: 1024x768 or higher recommended
- **Java**: JDK 8 or higher (Swing included)

## Notes

- **UI Framework**: Java Swing (javax.swing) - no external libraries required
- **Data Storage**: Java Object Serialization
- **Architecture**: 3-tier (Model-Service-UI)
- **Design Patterns**: Service Layer, MVC-inspired structure

## Support

For issues or questions:
1. Check that JDK is properly installed
2. Verify you're in the correct directory
3. Ensure all source files are present
4. Try cleaning (delete bin folder) and recompiling
