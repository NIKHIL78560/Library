@echo off
REM Library Management System - Startup Script

echo.
echo ========================================
echo    LIBRARY MANAGEMENT SYSTEM v1.0
echo ========================================
echo.

REM Set the project directory
set PROJECT_DIR=%~dp0

REM Check if bin directory exists
if not exist "%PROJECT_DIR%bin" (
    echo Error: Compiled files not found!
    echo Please compile the project first using:
    echo   javac -d bin src/main/java/com/library/*.java
    pause
    exit /b 1
)

REM Run the application
REM Note: If you have MySQL JDBC jar, use this command:
REM java -cp lib/mysql-connector-java-8.0.33.jar;bin com.library.LibraryManagementSystem

REM For now, running without JDBC (will show demo mode message)
java -cp bin com.library.LibraryManagementSystem

pause
