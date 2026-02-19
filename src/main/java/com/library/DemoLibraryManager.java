package com.library;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * DemoLibraryManager - Demo version with in-memory data storage
 * This version works without a database connection for demonstration
 */
public class DemoLibraryManager {
    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    private int nextBookId = 1;
    private int nextMemberId = 1;
    
    public DemoLibraryManager() {
        initializeSampleData();
    }
    
    /**
     * Initialize sample data for demo
     */
    private void initializeSampleData() {
        // Sample Books
        books.add(new Book(nextBookId++, "The Great Gatsby", "F. Scott Fitzgerald", "978-0743273565", 5, 199.99, "Fiction", true));
        books.add(new Book(nextBookId++, "To Kill a Mockingbird", "Harper Lee", "978-0061120084", 3, 249.99, "Fiction", true));
        books.add(new Book(nextBookId++, "1984", "George Orwell", "978-0451524935", 4, 299.99, "Dystopian", true));
        books.add(new Book(nextBookId++, "Pride and Prejudice", "Jane Austen", "978-0141439518", 2, 299.99, "Romance", true));
        books.add(new Book(nextBookId++, "The Catcher in the Rye", "J.D. Salinger", "978-0316769174", 6, 349.99, "Fiction", true));
        books.add(new Book(nextBookId++, "Moby Dick", "Herman Melville", "978-0142106647", 1, 349.99, "Adventure", true));
        books.add(new Book(nextBookId++, "The Hobbit", "J.R.R. Tolkien", "978-0547928227", 7, 449.99, "Fantasy", true));
        books.add(new Book(nextBookId++, "Harry Potter", "J.K. Rowling", "978-0439708180", 8, 399.99, "Fantasy", true));
        books.add(new Book(nextBookId++, "The Lord of the Rings", "J.R.R. Tolkien", "978-0544003415", 3, 599.99, "Fantasy", true));
        books.add(new Book(nextBookId++, "Sapiens", "Yuval Noah Harari", "978-0062316097", 4, 599.99, "Non-Fiction", true));
        
        // Sample Members
        LocalDate today = LocalDate.now();
        members.add(new Member(nextMemberId++, "Nikhil Kumar", "nikhil.kumar@email.com", "9876543210", "123 Main Street", today.minusDays(50), today.plusDays(315), true));
        members.add(new Member(nextMemberId++, "Rajesh Singh", "rajesh.singh@email.com", "9876543211", "456 Oak Avenue", today.minusDays(30), today.plusDays(335), true));
        members.add(new Member(nextMemberId++, "Priya Sharma", "priya.sharma@email.com", "9876543212", "789 Maple Drive", today.minusDays(20), today.plusDays(345), true));
        members.add(new Member(nextMemberId++, "Amit Patel", "amit.patel@email.com", "9876543213", "321 Pine Road", today.minusDays(10), today.plusDays(355), true));
        members.add(new Member(nextMemberId++, "Sneha Desai", "sneha.desai@email.com", "9876543214", "654 Elm Street", today, today.plusDays(365), true));
    }
    
    // ==================== BOOK OPERATIONS ====================
    
    public boolean addBook(Book book) {
        book.setBookId(nextBookId++);
        return books.add(book);
    }
    
    public List<Book> viewAllBooks() {
        return new ArrayList<>(books);
    }
    
    public List<Book> searchBookByTitle(String title) {
        List<Book> results = new ArrayList<>();
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                results.add(book);
            }
        }
        return results;
    }
    
    public boolean updateBook(Book book) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getBookId() == book.getBookId()) {
                books.set(i, book);
                return true;
            }
        }
        return false;
    }
    
    public boolean deleteBook(int bookId) {
        return books.removeIf(book -> book.getBookId() == bookId);
    }
    
    public Book getBookById(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                return book;
            }
        }
        return null;
    }
    
    // ==================== MEMBER OPERATIONS ====================
    
    public boolean addMember(Member member) {
        member.setMemberId(nextMemberId++);
        return members.add(member);
    }
    
    public List<Member> viewAllMembers() {
        return new ArrayList<>(members);
    }
    
    public List<Member> searchMemberByName(String name) {
        List<Member> results = new ArrayList<>();
        for (Member member : members) {
            if (member.getMemberName().toLowerCase().contains(name.toLowerCase())) {
                results.add(member);
            }
        }
        return results;
    }
    
    public boolean updateMember(Member member) {
        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getMemberId() == member.getMemberId()) {
                members.set(i, member);
                return true;
            }
        }
        return false;
    }
    
    public boolean deleteMember(int memberId) {
        return members.removeIf(member -> member.getMemberId() == memberId);
    }
    
    public Member getMemberById(int memberId) {
        for (Member member : members) {
            if (member.getMemberId() == memberId) {
                return member;
            }
        }
        return null;
    }
}
