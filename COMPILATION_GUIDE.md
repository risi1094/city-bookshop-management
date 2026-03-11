# How to Compile and Run City Bookshop Management System

## Prerequisites

1. **Java Development Kit (JDK)**
   - Version: JDK 8 or higher
   - Download from: https://www.oracle.com/java/technologies/downloads/
   - Verify installation: Open Command Prompt and type `java -version`

2. **JavaFX SDK** (If using JDK 11 or higher)
   - Download from: https://gluonhq.com/products/javafx/
   - Extract to a folder (e.g., `C:\javafx-sdk-21`)

---

## Method 1: Using Command Line (Windows)

### Step 1: Navigate to Project Directory
```cmd
cd "D:\City Bookshop"
```

### Step 2: Create bin Directory (if not exists)
```cmd
mkdir bin
```

### Step 3: Compile the Project

**For JDK 8:**
```cmd
cd src
javac -d ../bin -encoding UTF-8 main/*.java model/*.java service/*.java util/*.java ui/*.java
```

**For JDK 11+ (with JavaFX):**
```cmd
cd src
javac --module-path "C:\javafx-sdk-21\lib" --add-modules javafx.controls,javafx.fxml -d ../bin -encoding UTF-8 main/*.java model/*.java service/*.java util/*.java ui/*.java
```

### Step 4: Run the Application

**For JDK 8:**
```cmd
cd ../bin
java main.CityBookshopApp
```

**For JDK 11+ (with JavaFX):**
```cmd
cd ../bin
java --module-path "C:\javafx-sdk-21\lib" --add-modules javafx.controls,javafx.fxml main.CityBookshopApp
```

---

## Method 2: Using IntelliJ IDEA

### Step 1: Open Project
1. Launch IntelliJ IDEA
2. Click **Open**
3. Navigate to `D:\City Bookshop`
4. Click **OK**

### Step 2: Configure Project SDK
1. Go to **File** → **Project Structure** → **Project**
2. Set **Project SDK** to Java 8 or higher
3. Set **Project language level** to 8 or higher
4. Click **OK**

### Step 3: Configure JavaFX (For JDK 11+)
1. Go to **File** → **Project Structure** → **Libraries**
2. Click **+** → **Java**
3. Navigate to JavaFX SDK lib folder
4. Select all JAR files
5. Click **OK**

### Step 4: Add VM Options (For JDK 11+)
1. Click **Run** → **Edit Configurations**
2. Click **+** → **Application**
3. Name: City Bookshop
4. Main class: `main.CityBookshopApp`
5. VM options: `--module-path "C:\javafx-sdk-21\lib" --add-modules javafx.controls,javafx.fxml`
6. Click **OK**

### Step 5: Run the Application
1. Click **Run** → **Run 'CityBookshopApp'**
   OR
2. Right-click on `CityBookshopApp.java`
3. Select **Run 'CityBookshopApp.main()'**

---

## Method 3: Using Eclipse

### Step 1: Import Project
1. Launch Eclipse
2. **File** → **New** → **Java Project**
3. Uncheck "Use default location"
4. Browse to `D:\City Bookshop`
5. Project name: City Bookshop
6. Click **Finish**

### Step 2: Configure Build Path
1. Right-click on project → **Properties**
2. **Java Build Path** → **Source**
3. Make sure `src` folder is added
4. Click **Apply and Close**

### Step 3: Add JavaFX Library (For JDK 11+)
1. Right-click on project → **Properties**
2. **Java Build Path** → **Libraries**
3. Click **Add External JARs**
4. Navigate to JavaFX SDK lib folder
5. Select all JAR files
6. Click **Open** → **Apply and Close**

### Step 4: Configure Run Configuration (For JDK 11+)
1. **Run** → **Run Configurations**
2. Right-click **Java Application** → **New Configuration**
3. Name: City Bookshop
4. Project: City Bookshop
5. Main class: `main.CityBookshopApp`
6. Go to **Arguments** tab
7. VM arguments: `--module-path "C:\javafx-sdk-21\lib" --add-modules javafx.controls,javafx.fxml`
8. Click **Apply** → **Run**

### Step 5: Run the Application
1. Click **Run** → **Run**
   OR
2. Right-click on `CityBookshopApp.java`
3. Select **Run As** → **Java Application**

---

## Method 4: Using NetBeans

### Step 1: Create New Project
1. Launch NetBeans
2. **File** → **New Project**
3. Choose **Java** → **Java Application**
4. Click **Next**
5. Project Location: Browse to `D:\City Bookshop`
6. Project Folder: `D:\City Bookshop`
7. Click **Finish**

### Step 2: Add Source Files
1. If src folder is not recognized:
   - Right-click project → **Properties**
   - **Sources** → Set source package folders
   - Click **OK**

### Step 3: Add JavaFX Library (For JDK 11+)
1. Right-click project → **Properties**
2. **Libraries** → **Add JAR/Folder**
3. Navigate to JavaFX SDK lib folder
4. Select all JAR files
5. Click **OK**

### Step 4: Configure VM Options (For JDK 11+)
1. Right-click project → **Properties**
2. **Run**
3. VM Options: `--module-path "C:\javafx-sdk-21\lib" --add-modules javafx.controls,javafx.fxml`
4. Main Class: `main.CityBookshopApp`
5. Click **OK**

### Step 5: Run the Application
1. Click **Run** → **Run Project**
   OR
2. Press **F6**

---

## Creating an Executable JAR File

### Using IntelliJ IDEA:

1. **File** → **Project Structure** → **Artifacts**
2. Click **+** → **JAR** → **From modules with dependencies**
3. Main Class: `main.CityBookshopApp`
4. Extract to the target JAR: Select this option
5. Click **OK** → **Apply** → **OK**
6. **Build** → **Build Artifacts** → **Build**
7. JAR file will be in `out/artifacts/` folder

### Using Eclipse:

1. Right-click project → **Export**
2. **Java** → **Runnable JAR file**
3. Launch configuration: Select your run configuration
4. Export destination: Choose location
5. Library handling: Extract required libraries
6. Click **Finish**

### Using Command Line:

**Create manifest file (manifest.txt):**
```
Main-Class: main.CityBookshopApp
```

**Compile and create JAR:**
```cmd
cd "D:\City Bookshop"
jar cvfm CityBookshop.jar manifest.txt -C bin .
```

**Run the JAR:**
```cmd
java -jar CityBookshop.jar
```

**For JDK 11+ with JavaFX:**
```cmd
java --module-path "C:\javafx-sdk-21\lib" --add-modules javafx.controls,javafx.fxml -jar CityBookshop.jar
```

---

## Troubleshooting

### Error: "javac is not recognized"
**Solution:** Add Java to system PATH
1. Right-click **This PC** → **Properties**
2. **Advanced system settings** → **Environment Variables**
3. Under System Variables, select **Path** → **Edit**
4. Add Java bin directory (e.g., `C:\Program Files\Java\jdk-17\bin`)
5. Click **OK**
6. Restart Command Prompt

### Error: "Error: JavaFX runtime components are missing"
**Solution:** 
- Ensure JavaFX is properly configured
- Add `--module-path` and `--add-modules` arguments
- Verify JavaFX SDK path is correct

### Error: "Could not find or load main class"
**Solution:**
- Ensure you're in the correct directory
- Check that `.class` files are in the bin folder
- Verify main class path: `main.CityBookshopApp`

### Error: Compilation errors
**Solution:**
- Ensure all source files are present
- Check Java version compatibility
- Verify file encoding is UTF-8

---

## Default Login Credentials

After running the application for the first time:

**Manager:**
- Username: `admin`
- Password: `admin123`

**Cashier:**
- Username: `cashier`
- Password: `cash123`

---

## Project Structure After Compilation

```
D:\City Bookshop\
├── src/
│   ├── main/
│   │   └── CityBookshopApp.java
│   ├── model/
│   │   ├── User.java
│   │   ├── Cashier.java
│   │   ├── Manager.java
│   │   ├── Book.java
│   │   └── Category.java
│   ├── service/
│   │   ├── UserService.java
│   │   ├── BookService.java
│   │   └── CategoryService.java
│   ├── util/
│   │   └── FileHandler.java
│   └── ui/
│       ├── LoginWindow.java
│       ├── CashierDashboard.java
│       └── ManagerDashboard.java
├── bin/
│   ├── main/
│   ├── model/
│   ├── service/
│   ├── util/
│   └── ui/
├── data/
│   ├── users.dat
│   ├── books.dat
│   └── categories.dat
└── README.md
```

---

**Need Help?** Refer to the [USER_MANUAL.md](USER_MANUAL.md) for detailed usage instructions.
