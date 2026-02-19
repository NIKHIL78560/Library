# Library Management System

A comprehensive menu-driven Java application for managing library books and members with MySQL database integration using JDBC.

## Project Details
- **Title:** Library Management System
- **Language:** Java
- **Database:** MySQL
- **Connection:** JDBC
- **Password:** 1TJ23CS067

## Project Structure

```
LibraryManagementSystem/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/library/
│       │       ├── Book.java                    # Book model class
│       │       ├── Member.java                  # Member model class
│       │       ├── DatabaseConnection.java      # Database connection manager
│       │       ├── LibraryManager.java           # CRUD operations for books & members
│       │       └── LibraryManagementSystem.java  # Main menu-driven application
│       └── resources/
│           └── database_schema.sql              # SQL script for database setup
└── lib/                                         # Place JDBC JAR files here
```

## Features

### Book Management
- Add new books to the library
- View all books with details
- Search books by title
- Update book information
- Delete books from the library

### Member Management
- Register new members
- View all members
- Search members by name
- Update member information
- Delete members
- Automatic membership expiry date (1 year from registration)

## Prerequisites

1. **Java Development Kit (JDK)** - Version 8 or higher
2. **MySQL Server** - Running and accessible
3. **MySQL JDBC Driver (mysql-connector-java-8.x.x.jar or latest)**

## Setup Instructions

### Step 1: Configure MySQL Database

1. Open MySQL command line or MySQL Workbench
2. Execute the SQL script located at: `src/main/resources/database_schema.sql`
3. This will create the `library_management` database with all necessary tables and sample data

```sql
-- Copy the entire content from database_schema.sql and execute
```

### Step 2: Add JDBC JAR to Project

1. Download MySQL JDBC driver: `mysql-connector-java-8.x.x.jar` (or latest version)
2. Place the JAR file in the `lib/` directory
3. Add the JAR file to your project's classpath:
   - **Using IDE (Eclipse/IntelliJ):**
     - Right-click on project → Build Path → Add External Archive
     - Select the MySQL JDBC JAR file
   - **Using Command Line:**
     - Set the CLASSPATH environment variable

### Step 3: Configure Database Connection

The database connection details are in `DatabaseConnection.java`:
- **URL:** `jdbc:mysql://localhost:3306/library_management`
- **User:** `root`
- **Password:** `1TJ23CS067`
- **Driver:** `com.mysql.cj.jdbc.Driver`

Modify these settings if your MySQL configuration is different.

### Step 4: Compile and Run

#### Using IDE:
1. Open the project in your IDE (Eclipse, IntelliJ IDEA, VS Code)
2. Right-click on `LibraryManagementSystem.java`
3. Select "Run As" → "Java Application"

#### Using Command Line:

```bash
# Navigate to the project directory
cd LibraryManagementSystem

# Compile all Java files
javac -cp lib/mysql-connector-java-8.x.x.jar:. src/main/java/com/library/*.java -d bin/

# Run the application
java -cp lib/mysql-connector-java-8.x.x.jar:bin com.library.LibraryManagementSystem
```

**For Windows (use semicolon instead of colon):**
```bash
javac -cp lib/mysql-connector-java-8.x.x.jar;. src/main/java/com/library/*.java -d bin/
java -cp lib/mysql-connector-java-8.x.x.jar;bin com.library.LibraryManagementSystem
```

## Usage

When you run the application, you will see the following menu structure:

```
========================================
   LIBRARY MANAGEMENT SYSTEM v1.0
========================================

========== MAIN MENU ==========
1. Book Management
2. Member Management
3. Exit
Enter your choice: _
```

### Book Management Options:
- **1. Add New Book** - Enter book details to add a new book
- **2. View All Books** - Display all books in the library
- **3. Search Book by Title** - Find books by partial title match
- **4. Update Book Details** - Modify existing book information
- **5. Delete Book** - Remove a book from the library
- **6. Back to Main Menu** - Return to main menu

### Member Management Options:
- **1. Add New Member** - Register a new member
- **2. View All Members** - Display all registered members
- **3. Search Member by Name** - Find members by partial name match
- **4. Update Member Details** - Modify member information
- **5. Delete Member** - Remove a member from the system
- **6. Back to Main Menu** - Return to main menu

## Database Tables

### Books Table
| Field | Type | Description |
|-------|------|-------------|
| book_id | INT | Primary Key, Auto-increment |
| title | VARCHAR(255) | Book title |
| author | VARCHAR(100) | Author name |
| isbn | VARCHAR(20) | ISBN number (unique) |
| quantity | INT | Number of copies |
| price | DECIMAL(10,2) | Book price |
| category | VARCHAR(50) | Book category |
| available | BOOLEAN | Availability status |

### Members Table
| Field | Type | Description |
|-------|------|-------------|
| member_id | INT | Primary Key, Auto-increment |
| member_name | VARCHAR(100) | Member's full name |
| email | VARCHAR(100) | Member's email (unique) |
| phone_number | VARCHAR(15) | Contact number |
| address | VARCHAR(255) | Member's address |
| registration_date | DATE | Date of registration |
| expiry_date | DATE | Membership expiry date |
| active | BOOLEAN | Active status |

## Sample Data

The database comes pre-loaded with:
- **10 Sample Books** covering various genres (Fiction, Fantasy, Non-Fiction, etc.)
- **5 Sample Members** for testing purposes

## Troubleshooting

### Issue: "Connection failed!" or "MySQL JDBC Driver not found!"
**Solution:**
- Ensure MySQL JDBC JAR is in the lib folder
- Add the JAR to project classpath
- Verify JDBC driver version compatibility

### Issue: Database connection error
**Solution:**
- Verify MySQL server is running
- Check database credentials in `DatabaseConnection.java`
- Ensure database schema is created by running `database_schema.sql`

### Issue: "Access denied for user 'root'"
**Solution:**
- Update the password in `DatabaseConnection.java` with your MySQL password
- Current password is: `1TJ23CS067`

## Future Enhancements

1. Book issuance and return tracking
2. Fine management system for overdue books
3. Advanced search and filtering options
4. GUI interface using Swing/JavaFX
5. User authentication and role-based access
6. Report generation functionality
7. Email notifications for expiring memberships
8. ISBN barcode scanning integration

## Author
Developed as a comprehensive Java project with JDBC and MySQL integration.

## License
Educational Project

## Support
For any issues or queries, ensure:
1. MySQL server is running
2. JDBC driver is properly configured
3. Database schema is created
4. All Java files are in the correct package structure
