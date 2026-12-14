-- Student Management Database Setup Script
CREATE DATABASE IF NOT EXISTS studentdb;
USE studentdb;

-- 1. Users Table (for Authentication)
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(50) NOT NULL
);

-- Insert Default Admin User
INSERT INTO users (username, password) 
VALUES ('admin', 'admin123')
ON DUPLICATE KEY UPDATE username=username;

-- 2. Student Table (for CRUD operations)
CREATE TABLE IF NOT EXISTS student (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    marks INT NOT NULL
);

-- Insert Sample Student Data
INSERT INTO student (id, name, age, marks)
VALUES 
    (101, 'John Doe', 20, 85),
    (102, 'Priya Sharma', 21, 92)
ON DUPLICATE KEY UPDATE name=name;
