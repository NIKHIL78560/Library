@echo off
REM Library Management System - Complete Quick Start Guide
REM This script provides instructions for running the project

setlocal enabledelayedexpansion

cls
echo.
echo ================================================
echo    LIBRARY MANAGEMENT SYSTEM v1.0
echo    Quick Start Guide
echo ================================================
echo.

echo.
echo METHOD 1: RUN IN DEMO MODE (Recommended - No setup required)
echo ===========================================================
echo.
echo Command:
echo   cd C:\Users\Nikhil Kumar\Desktop\Prject\LibraryManagementSystem
echo   java -cp bin com.library.LibraryManagementSystem
echo.
echo Features:
echo   - Works immediately without MySQL
echo   - Includes 10 sample books
echo   - Includes 5 sample members
echo   - Full functionality test
echo   - Data resets when you exit
echo.

echo.
echo METHOD 2: RUN WITH MYSQL DATABASE (Production mode)
echo ===================================================
echo.
echo Step 1: Download JDBC Driver
echo   - Visit: https://dev.mysql.com/downloads/connector/j/
echo   - Download: mysql-connector-java-8.0.33.jar
echo   - Place in: lib/ folder
echo.
echo Step 2: Create Database
echo   - Open MySQL and run:
echo   - mysql -u root -p1TJ23CS067 ^< src\main\resources\setup.sql
echo.
echo Step 3: Run Application
echo   - Command:
echo   - java -cp lib/mysql-connector-java-8.0.33.jar;bin com.library.LibraryManagementSystem
echo.

echo.
echo PROJECT DETAILS
echo ===============
echo.
echo Database (MySQL):
echo   - Host: localhost
echo   - Port: 3306
echo   - Database: library_management
echo   - Username: root
echo   - Password: 1TJ23CS067
echo.
echo Project Structure:
echo   - Source Code: src/main/java/com/library/
echo   - Compiled Files: bin/
echo   - JDBC Library: lib/
echo   - Database Schema: src/main/resources/
echo.
echo Compiled Classes:
echo   - Book.java
echo   - Member.java
echo   - DatabaseConnection.java
echo   - LibraryManager.java
echo   - DemoLibraryManager.java
echo   - LibraryManagementSystem.java
echo.

echo.
echo QUICK VERIFICATION
echo ==================
echo.
echo 1. Check if project is compiled:
echo    dir bin\com\library\*.class
echo.
echo 2. Run in demo mode:
echo    java -cp bin com.library.LibraryManagementSystem
echo.
echo 3. Navigate menus:
echo    - Select "1" for Book Management
echo    - Select "2" to View All Books
echo    - Select "3" to exit
echo.

echo.
echo MENU NAVIGATION EXAMPLES
echo =========================
echo.
echo To View All Books:
echo   Main Menu (1) -> Book Management (2) -> View All Books -> Exit (6) -> Exit (3)
echo.
echo To Add a New Book:
echo   Main Menu (1) -> Book Management (1) -> Add New Book -> Fill in details
echo.
echo To Search for a Book:
echo   Main Menu (1) -> Book Management (3) -> Enter book title
echo.
echo To Add a Member:
echo   Main Menu (2) -> Member Management (1) -> Fill in member details
echo.

echo.
echo FILES AND DOCUMENTATION
echo =======================
echo.
echo - README.md              : Complete project documentation
echo - SETUP_GUIDE.md         : Detailed setup instructions
echo - PROJECT_COMPLETION.md  : Project status and features
echo - database_schema.sql    : SQL for database creation
echo - setup.sql              : Complete database setup script
echo.

echo.
echo TROUBLESHOOTING
echo ===============
echo.
echo Issue: "Exception in thread main"
echo Solution: Run in demo mode first (without JDBC)
echo.
echo Issue: "MySQL Driver not found"
echo Solution: Download JDBC JAR and place in lib/ folder
echo.
echo Issue: "Connection refused"
echo Solution: Start MySQL server or run in demo mode
echo.
echo Issue: "Database not found"
echo Solution: Execute src/main/resources/setup.sql in MySQL
echo.

echo.
echo READY TO START!
echo ===============
echo.
echo Next Steps:
echo 1. Open Command Prompt
echo 2. Navigate to project directory:
echo    cd C:\Users\Nikhil Kumar\Desktop\Prject\LibraryManagementSystem
echo 3. Run the application:
echo    java -cp bin com.library.LibraryManagementSystem
echo.
echo Enjoy using the Library Management System!
echo.

pause
