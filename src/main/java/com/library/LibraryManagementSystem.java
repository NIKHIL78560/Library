package com.library;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

/**
 * LibraryManagementSystem - Main menu-driven application
 */
public class LibraryManagementSystem {
    private static LibraryManager libraryManager;
    private static DemoLibraryManager demoManager;
    private static Scanner scanner;
    private static boolean isDemoMode = false;
    
    public static void main(String[] args) {
        DatabaseConnection.getConnection();
        
        // Check if we need to use demo mode
        if (DatabaseConnection.isDemoMode()) {
            isDemoMode = true;
            demoManager = new DemoLibraryManager();
            System.out.println("\n>>> RUNNING IN DEMO MODE (In-Memory) <<<");
            System.out.println("To use actual MySQL database:");
            System.out.println("1. Download JDBC: https://dev.mysql.com/downloads/connector/j/");
            System.out.println("2. Execute: src/main/resources/setup.sql in MySQL");
            System.out.println("3. Add JAR to classpath and rerun\n");
        } else {
            libraryManager = new LibraryManager();
        }
        
        scanner = new Scanner(System.in);
        
        System.out.println("========================================");
        System.out.println("   LIBRARY MANAGEMENT SYSTEM v1.0");
        System.out.println("========================================");
        
        mainMenu();
        
        scanner.close();
        DatabaseConnection.closeConnection();
    }
    
    /**
     * Main menu display
     */
    private static void mainMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Book Management");
            System.out.println("2. Member Management");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    bookMenu();
                    break;
                case 2:
                    memberMenu();
                    break;
                case 3:
                    System.out.println("Thank you for using Library Management System. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    /**
     * Book Management Menu
     */
    private static void bookMenu() {
        boolean bookMenuRunning = true;
        while (bookMenuRunning) {
            System.out.println("\n======== BOOK MANAGEMENT MENU ========");
            System.out.println("1. Add New Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book by Title");
            System.out.println("4. Update Book Details");
            System.out.println("5. Delete Book");
            System.out.println("6. Back to Main Menu");
            System.out.print("Enter your choice: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    viewAllBooks();
                    break;
                case 3:
                    searchBook();
                    break;
                case 4:
                    updateBook();
                    break;
                case 5:
                    deleteBook();
                    break;
                case 6:
                    bookMenuRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    /**
     * Member Management Menu
     */
    private static void memberMenu() {
        boolean memberMenuRunning = true;
        while (memberMenuRunning) {
            System.out.println("\n======== MEMBER MANAGEMENT MENU ========");
            System.out.println("1. Add New Member");
            System.out.println("2. View All Members");
            System.out.println("3. Search Member by Name");
            System.out.println("4. Update Member Details");
            System.out.println("5. Delete Member");
            System.out.println("6. Back to Main Menu");
            System.out.print("Enter your choice: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    addMember();
                    break;
                case 2:
                    viewAllMembers();
                    break;
                case 3:
                    searchMember();
                    break;
                case 4:
                    updateMember();
                    break;
                case 5:
                    deleteMember();
                    break;
                case 6:
                    memberMenuRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    // ==================== BOOK OPERATIONS ====================
    
    private static void addBook() {
        System.out.println("\n--- Add New Book ---");
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();
        
        System.out.print("Enter author name: ");
        String author = scanner.nextLine();
        
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();
        
        System.out.print("Enter quantity: ");
        int quantity = getIntInput();
        
        System.out.print("Enter price: ");
        double price = getDoubleInput();
        
        System.out.print("Enter category: ");
        String category = scanner.nextLine();
        
        Book book = new Book(title, author, isbn, quantity, price, category);
        boolean result = isDemoMode ? demoManager.addBook(book) : libraryManager.addBook(book);
        if (result) {
            System.out.println("Book added successfully!");
        } else {
            System.out.println("Failed to add book!");
        }
    }
    
    private static void viewAllBooks() {
        System.out.println("\n--- All Books ---");
        List<Book> books = isDemoMode ? demoManager.viewAllBooks() : libraryManager.viewAllBooks();
        if (books.isEmpty()) {
            System.out.println("No books found!");
        } else {
            System.out.printf("%-5s %-30s %-20s %-15s %-8s %-8s %-15s %-10s%n", 
                             "ID", "Title", "Author", "ISBN", "Qty", "Price", "Category", "Available");
            System.out.println("=".repeat(120));
            for (Book book : books) {
                System.out.printf("%-5d %-30s %-20s %-15s %-8d %-8.2f %-15s %-10s%n",
                    book.getBookId(),
                    truncate(book.getTitle(), 30),
                    truncate(book.getAuthor(), 20),
                    truncate(book.getIsbn(), 15),
                    book.getQuantity(),
                    book.getPrice(),
                    truncate(book.getCategory(), 15),
                    book.isAvailable() ? "Yes" : "No");
            }
        }
    }
    
    private static void searchBook() {
        System.out.println("\n--- Search Book ---");
        System.out.print("Enter book title (or part of it): ");
        String title = scanner.nextLine();
        
        List<Book> books = isDemoMode ? demoManager.searchBookByTitle(title) : libraryManager.searchBookByTitle(title);
        if (books.isEmpty()) {
            System.out.println("No books found with title: " + title);
        } else {
            System.out.printf("%-5s %-30s %-20s %-15s %-8s %-8s %-15s %-10s%n", 
                             "ID", "Title", "Author", "ISBN", "Qty", "Price", "Category", "Available");
            System.out.println("=".repeat(120));
            for (Book book : books) {
                System.out.printf("%-5d %-30s %-20s %-15s %-8d %-8.2f %-15s %-10s%n",
                    book.getBookId(),
                    truncate(book.getTitle(), 30),
                    truncate(book.getAuthor(), 20),
                    truncate(book.getIsbn(), 15),
                    book.getQuantity(),
                    book.getPrice(),
                    truncate(book.getCategory(), 15),
                    book.isAvailable() ? "Yes" : "No");
            }
        }
    }
    
    private static void updateBook() {
        System.out.println("\n--- Update Book ---");
        System.out.print("Enter book ID to update: ");
        int bookId = getIntInput();
        
        Book book = isDemoMode ? demoManager.getBookById(bookId) : libraryManager.getBookById(bookId);
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }
        
        System.out.println("Current details: " + book);
        
        System.out.print("Enter new title (press Enter to keep current): ");
        String title = scanner.nextLine();
        if (!title.isEmpty()) book.setTitle(title);
        
        System.out.print("Enter new author (press Enter to keep current): ");
        String author = scanner.nextLine();
        if (!author.isEmpty()) book.setAuthor(author);
        
        System.out.print("Enter new ISBN (press Enter to keep current): ");
        String isbn = scanner.nextLine();
        if (!isbn.isEmpty()) book.setIsbn(isbn);
        
        System.out.print("Enter new quantity (press Enter to keep current): ");
        String qtyStr = scanner.nextLine();
        if (!qtyStr.isEmpty()) book.setQuantity(Integer.parseInt(qtyStr));
        
        System.out.print("Enter new price (press Enter to keep current): ");
        String priceStr = scanner.nextLine();
        if (!priceStr.isEmpty()) book.setPrice(Double.parseDouble(priceStr));
        
        System.out.print("Enter new category (press Enter to keep current): ");
        String category = scanner.nextLine();
        if (!category.isEmpty()) book.setCategory(category);
        
        boolean updateResult = isDemoMode ? demoManager.updateBook(book) : libraryManager.updateBook(book);
        if (updateResult) {
            System.out.println("Book updated successfully!");
        } else {
            System.out.println("Failed to update book!");
        }
    }
    
    private static void deleteBook() {
        System.out.println("\n--- Delete Book ---");
        System.out.print("Enter book ID to delete: ");
        int bookId = getIntInput();
        
        Book book = isDemoMode ? demoManager.getBookById(bookId) : libraryManager.getBookById(bookId);
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }
        
        System.out.println("Book details: " + book);
        System.out.print("Are you sure you want to delete this book? (yes/no): ");
        String confirmation = scanner.nextLine();
        
        if (confirmation.equalsIgnoreCase("yes")) {
            boolean deleteResult = isDemoMode ? demoManager.deleteBook(bookId) : libraryManager.deleteBook(bookId);
            if (deleteResult) {
                System.out.println("Book deleted successfully!");
            } else {
                System.out.println("Failed to delete book!");
            }
        } else {
            System.out.println("Deletion cancelled!");
        }
    }
    
    // ==================== MEMBER OPERATIONS ====================
    
    private static void addMember() {
        System.out.println("\n--- Add New Member ---");
        System.out.print("Enter member name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        
        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();
        
        System.out.print("Enter address: ");
        String address = scanner.nextLine();
        
        LocalDate registrationDate = LocalDate.now();
        LocalDate expiryDate = registrationDate.plusYears(1); // 1 year validity
        
        Member member = new Member(name, email, phone, address, registrationDate, expiryDate);
        boolean addResult = isDemoMode ? demoManager.addMember(member) : libraryManager.addMember(member);
        if (addResult) {
            System.out.println("Member added successfully!");
            System.out.println("Registration Date: " + registrationDate);
            System.out.println("Expiry Date: " + expiryDate);
        } else {
            System.out.println("Failed to add member!");
        }
    }
    
    private static void viewAllMembers() {
        System.out.println("\n--- All Members ---");
        List<Member> members = isDemoMode ? demoManager.viewAllMembers() : libraryManager.viewAllMembers();
        if (members.isEmpty()) {
            System.out.println("No members found!");
        } else {
            System.out.printf("%-6s %-20s %-25s %-15s %-25s %-12s %-12s %-8s%n",
                             "ID", "Name", "Email", "Phone", "Address", "Reg Date", "Exp Date", "Active");
            System.out.println("=".repeat(140));
            for (Member member : members) {
                System.out.printf("%-6d %-20s %-25s %-15s %-25s %-12s %-12s %-8s%n",
                    member.getMemberId(),
                    truncate(member.getMemberName(), 20),
                    truncate(member.getEmail(), 25),
                    truncate(member.getPhoneNumber(), 15),
                    truncate(member.getAddress(), 25),
                    member.getRegistrationDate(),
                    member.getExpiryDate(),
                    member.isActive() ? "Yes" : "No");
            }
        }
    }
    
    private static void searchMember() {
        System.out.println("\n--- Search Member ---");
        System.out.print("Enter member name (or part of it): ");
        String name = scanner.nextLine();
        
        List<Member> members = isDemoMode ? demoManager.searchMemberByName(name) : libraryManager.searchMemberByName(name);
        if (members.isEmpty()) {
            System.out.println("No members found with name: " + name);
        } else {
            System.out.printf("%-6s %-20s %-25s %-15s %-25s %-12s %-12s %-8s%n",
                             "ID", "Name", "Email", "Phone", "Address", "Reg Date", "Exp Date", "Active");
            System.out.println("=".repeat(140));
            for (Member member : members) {
                System.out.printf("%-6d %-20s %-25s %-15s %-25s %-12s %-12s %-8s%n",
                    member.getMemberId(),
                    truncate(member.getMemberName(), 20),
                    truncate(member.getEmail(), 25),
                    truncate(member.getPhoneNumber(), 15),
                    truncate(member.getAddress(), 25),
                    member.getRegistrationDate(),
                    member.getExpiryDate(),
                    member.isActive() ? "Yes" : "No");
            }
        }
    }
    
    private static void updateMember() {
        System.out.println("\n--- Update Member ---");
        System.out.print("Enter member ID to update: ");
        int memberId = getIntInput();
        
        Member member = isDemoMode ? demoManager.getMemberById(memberId) : libraryManager.getMemberById(memberId);
        if (member == null) {
            System.out.println("Member not found!");
            return;
        }
        
        System.out.println("Current details: " + member);
        
        System.out.print("Enter new name (press Enter to keep current): ");
        String name = scanner.nextLine();
        if (!name.isEmpty()) member.setMemberName(name);
        
        System.out.print("Enter new email (press Enter to keep current): ");
        String email = scanner.nextLine();
        if (!email.isEmpty()) member.setEmail(email);
        
        System.out.print("Enter new phone (press Enter to keep current): ");
        String phone = scanner.nextLine();
        if (!phone.isEmpty()) member.setPhoneNumber(phone);
        
        System.out.print("Enter new address (press Enter to keep current): ");
        String address = scanner.nextLine();
        if (!address.isEmpty()) member.setAddress(address);
        
        boolean updateResult = isDemoMode ? demoManager.updateMember(member) : libraryManager.updateMember(member);
        if (updateResult) {
            System.out.println("Member updated successfully!");
        } else {
            System.out.println("Failed to update member!");
        }
    }
    
    private static void deleteMember() {
        System.out.println("\n--- Delete Member ---");
        System.out.print("Enter member ID to delete: ");
        int memberId = getIntInput();
        
        Member member = isDemoMode ? demoManager.getMemberById(memberId) : libraryManager.getMemberById(memberId);
        if (member == null) {
            System.out.println("Member not found!");
            return;
        }
        
        System.out.println("Member details: " + member);
        System.out.print("Are you sure you want to delete this member? (yes/no): ");
        String confirmation = scanner.nextLine();
        
        if (confirmation.equalsIgnoreCase("yes")) {
            boolean deleteResult = isDemoMode ? demoManager.deleteMember(memberId) : libraryManager.deleteMember(memberId);
            if (deleteResult) {
                System.out.println("Member deleted successfully!");
            } else {
                System.out.println("Failed to delete member!");
            }
        } else {
            System.out.println("Deletion cancelled!");
        }
    }
    
    // ==================== UTILITY METHODS ====================
    
    private static int getIntInput() {
        int value = 0;
        try {
            value = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a number.");
        }
        return value;
    }
    
    private static double getDoubleInput() {
        double value = 0.0;
        try {
            value = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a number.");
        }
        return value;
    }
    
    private static String truncate(String str, int length) {
        if (str.length() > length) {
            return str.substring(0, length - 2) + "..";
        }
        return str;
    }
}
