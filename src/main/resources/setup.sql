-- Library Management System Database Setup
-- Execute this file in MySQL to create the database and tables

-- Create database
CREATE DATABASE IF NOT EXISTS library_management;

-- Use the database
USE library_management;

-- Create Books table
CREATE TABLE IF NOT EXISTS books (
    book_id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(100) NOT NULL,
    isbn VARCHAR(20) UNIQUE NOT NULL,
    quantity INT NOT NULL DEFAULT 1,
    price DECIMAL(10, 2) NOT NULL,
    category VARCHAR(50) NOT NULL,
    available BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_title (title),
    INDEX idx_author (author),
    INDEX idx_category (category)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Create Members table
CREATE TABLE IF NOT EXISTS members (
    member_id INT AUTO_INCREMENT PRIMARY KEY,
    member_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone_number VARCHAR(15) NOT NULL,
    address VARCHAR(255) NOT NULL,
    registration_date DATE NOT NULL,
    expiry_date DATE NOT NULL,
    active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_member_name (member_name),
    INDEX idx_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Create Transactions table
CREATE TABLE IF NOT EXISTS transactions (
    transaction_id INT AUTO_INCREMENT PRIMARY KEY,
    member_id INT NOT NULL,
    book_id INT NOT NULL,
    issue_date DATE NOT NULL,
    return_date DATE,
    status VARCHAR(20) DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (member_id) REFERENCES members(member_id) ON DELETE CASCADE,
    FOREIGN KEY (book_id) REFERENCES books(book_id) ON DELETE CASCADE,
    INDEX idx_member_id (member_id),
    INDEX idx_book_id (book_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Insert sample books
INSERT INTO books (title, author, isbn, quantity, price, category) VALUES
('The Great Gatsby', 'F. Scott Fitzgerald', '978-0743273565', 5, 199.99, 'Fiction'),
('To Kill a Mockingbird', 'Harper Lee', '978-0061120084', 3, 249.99, 'Fiction'),
('1984', 'George Orwell', '978-0451524935', 4, 299.99, 'Dystopian'),
('Pride and Prejudice', 'Jane Austen', '978-0141439518', 2, 299.99, 'Romance'),
('The Catcher in the Rye', 'J.D. Salinger', '978-0316769174', 6, 349.99, 'Fiction'),
('Moby Dick', 'Herman Melville', '978-0142106647', 1, 349.99, 'Adventure'),
('The Hobbit', 'J.R.R. Tolkien', '978-0547928227', 7, 449.99, 'Fantasy'),
('Harry Potter and the Philosophers Stone', 'J.K. Rowling', '978-0439708180', 8, 399.99, 'Fantasy'),
('The Lord of the Rings', 'J.R.R. Tolkien', '978-0544003415', 3, 599.99, 'Fantasy'),
('Sapiens', 'Yuval Noah Harari', '978-0062316097', 4, 599.99, 'Non-Fiction');

-- Insert sample members
INSERT INTO members (member_name, email, phone_number, address, registration_date, expiry_date) VALUES
('Nikhil Kumar', 'nikhil.kumar@email.com', '9876543210', '123 Main Street, City', '2026-01-01', '2027-01-01'),
('Rajesh Singh', 'rajesh.singh@email.com', '9876543211', '456 Oak Avenue, Town', '2026-01-05', '2027-01-05'),
('Priya Sharma', 'priya.sharma@email.com', '9876543212', '789 Maple Drive, Village', '2026-01-10', '2027-01-10'),
('Amit Patel', 'amit.patel@email.com', '9876543213', '321 Pine Road, City', '2026-01-15', '2027-01-15'),
('Sneha Desai', 'sneha.desai@email.com', '9876543214', '654 Elm Street, Town', '2026-01-20', '2027-01-20');

-- Show results
SELECT 'Database setup completed!' AS message;
SELECT COUNT(*) as total_books FROM books;
SELECT COUNT(*) as total_members FROM members;
