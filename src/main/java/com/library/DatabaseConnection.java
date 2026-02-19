package com.library;

import java.sql.*;

/**
 * DatabaseConnection class handles the connection to MySQL database
 * This version includes better error handling and demo mode support
 */
public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/library_management";
    private static final String USER = "root";
    private static final String PASSWORD = "1TJ23CS067";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    
    private static Connection connection;
    private static boolean isDemoMode = false;
    
    /**
     * Establish connection to the database
     * @return Connection object
     */
    public static Connection getConnection() {
        if (connection == null) {
            try {
                Class.forName(DRIVER);
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("✓ Database connected successfully!");
                isDemoMode = false;
            } catch (ClassNotFoundException e) {
                System.out.println("✗ MySQL JDBC Driver not found!");
                System.out.println("  Action: Download mysql-connector-java-8.0.33.jar from https://dev.mysql.com/downloads/connector/j/");
                System.out.println("  Place it in the 'lib' folder and add to classpath");
                isDemoMode = true;
            } catch (SQLException e) {
                System.out.println("✗ Connection to database failed!");
                System.out.println("  Error: " + e.getMessage());
                System.out.println("  Make sure MySQL server is running and database 'library_management' exists");
                isDemoMode = true;
            }
        }
        return connection;
    }
    
    /**
     * Check if running in demo mode (without actual database)
     */
    public static boolean isDemoMode() {
        return isDemoMode;
    }
    
    /**
     * Close the database connection
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("✓ Database connection closed!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
