-- Student Information Management System - Database Setup Script
-- Run this in MySQL Workbench or MySQL Command Line

-- Create Database
CREATE DATABASE IF NOT EXISTS student_db;
USE student_db;

-- Create Users Table (Authentication)
CREATE TABLE IF NOT EXISTS users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) DEFAULT 'User',
    is_active BOOLEAN DEFAULT true,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_login TIMESTAMP NULL
);

-- Create Students Table
CREATE TABLE IF NOT EXISTS students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(15),
    date_of_birth DATE,
    enrollment_date DATE NOT NULL,
    course VARCHAR(100),
    status VARCHAR(20) DEFAULT 'Active',
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Create Audit Logs Table (Optional - for tracking changes)
CREATE TABLE IF NOT EXISTS audit_logs (
    log_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    action VARCHAR(50),
    affected_table VARCHAR(50),
    record_id INT,
    change_details TEXT,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

-- Insert Default Users
-- Admin account
INSERT INTO users (username, password, role, is_active) 
VALUES ('admin', 'admin123', 'Admin', true);

-- Standard user account
INSERT INTO users (username, password, role, is_active) 
VALUES ('user1', 'pass123', 'User', true);

-- Insert Sample Students (Optional)
INSERT INTO students (first_name, last_name, email, phone, date_of_birth, enrollment_date, course, status) 
VALUES 
('Michael', 'Chen', 'michael.chen@university.edu', '5551234567', '2003-07-20', '2024-01-15', 'Computer Science', 'Active'),
('Sarah', 'Williams', 'sarah.williams@university.edu', '5559876543', '2004-05-15', '2024-09-01', 'Engineering', 'Active'),
('James', 'Rodriguez', 'james.rodriguez@university.edu', '5552468135', '2003-12-10', '2023-09-01', 'Business Administration', 'Inactive'),
('Emily', 'Johnson', 'emily.johnson@university.edu', '5553579135', '2004-02-28', '2024-01-20', 'Data Science', 'Active'),
('David', 'Smith', 'david.smith@university.edu', '5554681357', '2003-11-05', '2024-06-15', 'Computer Science', 'On Leave');

-- Verify the data was inserted
SELECT 'Users Created:' AS Info;
SELECT COUNT(*) as user_count FROM users;

SELECT 'Students Created:' AS Info;
SELECT COUNT(*) as student_count FROM students;

-- List all users
SELECT '=== Users ===' AS Info;
SELECT * FROM users;

-- List all students (initially should show 5 sample students)
SELECT '=== Students ===' AS Info;
SELECT * FROM students;

-- Test query: Count students by course
SELECT '=== Students by Course ===' AS Info;
SELECT course, COUNT(*) as count FROM students GROUP BY course;

-- Test query: Count students by status
SELECT '=== Students by Status ===' AS Info;
SELECT status, COUNT(*) as count FROM students GROUP BY status;
