package com.library;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * LibraryManager class handles all database operations for Books and Members
 */
public class LibraryManager {
    private Connection connection;
    
    public LibraryManager() {
        this.connection = DatabaseConnection.getConnection();
    }
    
    // ==================== BOOK OPERATIONS ====================
    
    /**
     * Add a new book to the library
     */
    public boolean addBook(Book book) {
        String query = "INSERT INTO books (title, author, isbn, quantity, price, category, available) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, book.getTitle());
            stmt.setString(2, book.getAuthor());
            stmt.setString(3, book.getIsbn());
            stmt.setInt(4, book.getQuantity());
            stmt.setDouble(5, book.getPrice());
            stmt.setString(6, book.getCategory());
            stmt.setBoolean(7, book.isAvailable());
            
            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            System.out.println("Error adding book: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * View all books in the library
     */
    public List<Book> viewAllBooks() {
        List<Book> books = new ArrayList<>();
        String query = "SELECT * FROM books";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                Book book = new Book(
                    rs.getInt("book_id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("isbn"),
                    rs.getInt("quantity"),
                    rs.getDouble("price"),
                    rs.getString("category"),
                    rs.getBoolean("available")
                );
                books.add(book);
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving books: " + e.getMessage());
        }
        return books;
    }
    
    /**
     * Search for books by title
     */
    public List<Book> searchBookByTitle(String title) {
        List<Book> books = new ArrayList<>();
        String query = "SELECT * FROM books WHERE title LIKE ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, "%" + title + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Book book = new Book(
                        rs.getInt("book_id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("isbn"),
                        rs.getInt("quantity"),
                        rs.getDouble("price"),
                        rs.getString("category"),
                        rs.getBoolean("available")
                    );
                    books.add(book);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error searching books: " + e.getMessage());
        }
        return books;
    }
    
    /**
     * Update book details
     */
    public boolean updateBook(Book book) {
        String query = "UPDATE books SET title=?, author=?, isbn=?, quantity=?, price=?, category=?, available=? WHERE book_id=?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, book.getTitle());
            stmt.setString(2, book.getAuthor());
            stmt.setString(3, book.getIsbn());
            stmt.setInt(4, book.getQuantity());
            stmt.setDouble(5, book.getPrice());
            stmt.setString(6, book.getCategory());
            stmt.setBoolean(7, book.isAvailable());
            stmt.setInt(8, book.getBookId());
            
            int rowsUpdated = stmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            System.out.println("Error updating book: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Delete a book from the library
     */
    public boolean deleteBook(int bookId) {
        String query = "DELETE FROM books WHERE book_id=?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, bookId);
            int rowsDeleted = stmt.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            System.out.println("Error deleting book: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get book by ID
     */
    public Book getBookById(int bookId) {
        String query = "SELECT * FROM books WHERE book_id=?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, bookId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Book(
                        rs.getInt("book_id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("isbn"),
                        rs.getInt("quantity"),
                        rs.getDouble("price"),
                        rs.getString("category"),
                        rs.getBoolean("available")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving book: " + e.getMessage());
        }
        return null;
    }
    
    // ==================== MEMBER OPERATIONS ====================
    
    /**
     * Add a new member to the library
     */
    public boolean addMember(Member member) {
        String query = "INSERT INTO members (member_name, email, phone_number, address, registration_date, expiry_date, active) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, member.getMemberName());
            stmt.setString(2, member.getEmail());
            stmt.setString(3, member.getPhoneNumber());
            stmt.setString(4, member.getAddress());
            stmt.setDate(5, java.sql.Date.valueOf(member.getRegistrationDate()));
            stmt.setDate(6, java.sql.Date.valueOf(member.getExpiryDate()));
            stmt.setBoolean(7, member.isActive());
            
            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            System.out.println("Error adding member: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * View all members
     */
    public List<Member> viewAllMembers() {
        List<Member> members = new ArrayList<>();
        String query = "SELECT * FROM members";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                Member member = new Member(
                    rs.getInt("member_id"),
                    rs.getString("member_name"),
                    rs.getString("email"),
                    rs.getString("phone_number"),
                    rs.getString("address"),
                    rs.getDate("registration_date").toLocalDate(),
                    rs.getDate("expiry_date").toLocalDate(),
                    rs.getBoolean("active")
                );
                members.add(member);
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving members: " + e.getMessage());
        }
        return members;
    }
    
    /**
     * Search for members by name
     */
    public List<Member> searchMemberByName(String name) {
        List<Member> members = new ArrayList<>();
        String query = "SELECT * FROM members WHERE member_name LIKE ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, "%" + name + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Member member = new Member(
                        rs.getInt("member_id"),
                        rs.getString("member_name"),
                        rs.getString("email"),
                        rs.getString("phone_number"),
                        rs.getString("address"),
                        rs.getDate("registration_date").toLocalDate(),
                        rs.getDate("expiry_date").toLocalDate(),
                        rs.getBoolean("active")
                    );
                    members.add(member);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error searching members: " + e.getMessage());
        }
        return members;
    }
    
    /**
     * Update member details
     */
    public boolean updateMember(Member member) {
        String query = "UPDATE members SET member_name=?, email=?, phone_number=?, address=?, registration_date=?, expiry_date=?, active=? WHERE member_id=?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, member.getMemberName());
            stmt.setString(2, member.getEmail());
            stmt.setString(3, member.getPhoneNumber());
            stmt.setString(4, member.getAddress());
            stmt.setDate(5, java.sql.Date.valueOf(member.getRegistrationDate()));
            stmt.setDate(6, java.sql.Date.valueOf(member.getExpiryDate()));
            stmt.setBoolean(7, member.isActive());
            stmt.setInt(8, member.getMemberId());
            
            int rowsUpdated = stmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            System.out.println("Error updating member: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Delete a member
     */
    public boolean deleteMember(int memberId) {
        String query = "DELETE FROM members WHERE member_id=?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, memberId);
            int rowsDeleted = stmt.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            System.out.println("Error deleting member: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get member by ID
     */
    public Member getMemberById(int memberId) {
        String query = "SELECT * FROM members WHERE member_id=?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, memberId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Member(
                        rs.getInt("member_id"),
                        rs.getString("member_name"),
                        rs.getString("email"),
                        rs.getString("phone_number"),
                        rs.getString("address"),
                        rs.getDate("registration_date").toLocalDate(),
                        rs.getDate("expiry_date").toLocalDate(),
                        rs.getBoolean("active")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving member: " + e.getMessage());
        }
        return null;
    }
}
