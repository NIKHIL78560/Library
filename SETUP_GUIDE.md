# Library Management System - Setup Guide

## Quick Start Guide

### Prerequisites
- Java JDK 8 or higher
- MySQL Server installed and running
- MySQL JDBC Driver JAR file

### Step-by-Step Setup

#### 1. Database Setup
```sql
-- Execute the database_schema.sql file in MySQL:
-- You can run it using:
-- - MySQL Command Line: mysql -u root -p < database_schema.sql
-- - MySQL Workbench: Open and execute the file
-- - Any MySQL IDE: Open and run the SQL script
```

Database created:
- Database name: `library_management`
- Default credentials: username = `root`, password = `1TJ23CS067`

#### 2. JDBC Driver Setup
- Download MySQL JDBC Connector: https://dev.mysql.com/downloads/connector/j/
- Extract the JAR file
- Place it in: `LibraryManagementSystem/lib/` folder
- File should be named: `mysql-connector-java-x.x.x.jar`

#### 3. Compilation

**Windows:**
```bash
cd LibraryManagementSystem
javac -cp lib/mysql-connector-java-8.0.33.jar;. src/main/java/com/library/*.java -d bin/
```

**Linux/Mac:**
```bash
cd LibraryManagementSystem
javac -cp lib/mysql-connector-java-8.0.33.jar:. src/main/java/com/library/*.java -d bin/
```

#### 4. Run Application

**Windows:**
```bash
java -cp lib/mysql-connector-java-8.0.33.jar;bin com.library.LibraryManagementSystem
```

**Linux/Mac:**
```bash
java -cp lib/mysql-connector-java-8.0.33.jar:bin com.library.LibraryManagementSystem
```

### Using IDE (Recommended)

#### IntelliJ IDEA:
1. Open project
2. Go to File → Project Structure → Libraries
3. Click "+" → "Java" → Select MySQL JAR file
4. Right-click `LibraryManagementSystem.java` → Run 'LibraryManagementSystem'

#### Eclipse:
1. Right-click Project → Build Path → Configure Build Path
2. Click "Add External JAR" → Select MySQL JAR
3. Right-click `LibraryManagementSystem.java` → Run As → Java Application

#### VS Code:
1. Install "Extension Pack for Java" (Microsoft)
2. Place MySQL JAR in lib folder
3. Create `.classpath` file with JAR reference
4. Press Ctrl+F5 to run

### Database Connection Settings

File: `src/main/java/com/library/DatabaseConnection.java`

```java
private static final String URL = "jdbc:mysql://localhost:3306/library_management";
private static final String USER = "root";
private static final String PASSWORD = "1TJ23CS067";
```

**To modify:**
- Change `URL` if MySQL runs on different host/port
- Change `USER` if you use different MySQL username
- Change `PASSWORD` to your MySQL password

### Expected Output on Startup

```
========================================
   LIBRARY MANAGEMENT SYSTEM v1.0
========================================
Database connected successfully!

========== MAIN MENU ==========
1. Book Management
2. Member Management
3. Exit
Enter your choice:
```

### Sample Operations

#### Add a Book:
1. Select "1. Book Management"
2. Select "1. Add New Book"
3. Enter details as prompted
4. Confirmation message appears

#### Add a Member:
1. Select "2. Member Management"
2. Select "1. Add New Member"
3. Enter details as prompted
4. Automatically assigned 1-year membership

#### Search:
- Can search books by title (partial match allowed)
- Can search members by name (partial match allowed)

### MySQL Connection Troubleshooting

**Error: "Communications link failure"**
- Solution: MySQL server not running. Start MySQL service.

**Error: "Access denied for user"**
- Solution: Wrong password. Update password in DatabaseConnection.java

**Error: "Unknown database 'library_management'"**
- Solution: Run database_schema.sql first to create database

**Error: "Driver not found"**
- Solution: Add JDBC JAR to classpath properly

### File Locations

```
LibraryManagementSystem/
├── lib/
│   └── mysql-connector-java-8.0.33.jar    ← Place JDBC JAR here
├── src/main/java/com/library/
│   ├── DatabaseConnection.java             ← Database config
│   ├── LibraryManagementSystem.java         ← Run this main class
│   ├── LibraryManager.java
│   ├── Book.java
│   └── Member.java
├── src/main/resources/
│   └── database_schema.sql                  ← Run this for DB setup
└── README.md
```

### Common Issues and Solutions

| Issue | Cause | Solution |
|-------|-------|----------|
| ClassNotFoundException | JDBC JAR missing | Add MySQL connector JAR to lib/ and classpath |
| SQLException | Database doesn't exist | Run database_schema.sql |
| Access Denied | Wrong credentials | Update password in DatabaseConnection.java |
| Connection Timeout | MySQL not running | Start MySQL service |
| No tables found | Schema not executed | Execute database_schema.sql in MySQL |

### Verifying Setup

To verify everything is working:

1. **Check MySQL Connection:**
   ```sql
   mysql -u root -p1TJ23CS067 -e "USE library_management; SELECT COUNT(*) FROM books;"
   ```
   Should return: 10

2. **Check JDBC JAR:**
   ```bash
   ls -l lib/mysql-connector-java*.jar
   ```
   Should show the JAR file exists

3. **Compile Test:**
   ```bash
   javac -version
   ```
   Should show Java version 8 or higher

4. **Run Application:**
   Execute the Java application and see the main menu

### Next Steps

Once setup is complete:
1. Explore Book Management features
2. Explore Member Management features
3. Try adding/searching/updating/deleting records
4. Test with sample data provided

### Important Notes

- Password for all database operations: `1TJ23CS067`
- Membership validity: 1 year from registration
- All dates in YYYY-MM-DD format
- ISBN must be unique
- Email must be unique
- Use appropriate data types for all inputs

### Backing Up Your Database

```sql
mysqldump -u root -p1TJ23CS067 library_management > library_backup.sql
```

### Restoring Your Database

```sql
mysql -u root -p1TJ23CS067 library_management < library_backup.sql
```

For detailed information, see README.md in the project root.
