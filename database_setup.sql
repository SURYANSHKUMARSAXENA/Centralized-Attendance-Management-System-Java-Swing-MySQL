-- Centralized Attendance Management System Database
-- Drop and recreate the database
DROP DATABASE IF EXISTS ams_db;
CREATE DATABASE IF NOT EXISTS ams_db;
USE ams_db;

-- Admin Table (Full Access)
CREATE TABLE IF NOT EXISTS admin (
    id INT PRIMARY KEY AUTO_INCREMENT,
    admin_id VARCHAR(50) UNIQUE NOT NULL,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    password VARCHAR(50) NOT NULL,
    role VARCHAR(20) DEFAULT 'ADMIN',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Branch Table (College Branches)
CREATE TABLE IF NOT EXISTS branch (
    id INT PRIMARY KEY AUTO_INCREMENT,
    branch_code VARCHAR(10) UNIQUE NOT NULL,
    branch_name VARCHAR(100) NOT NULL,
    department_head VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Class Table (Classes under each branch)
CREATE TABLE IF NOT EXISTS class (
    id INT PRIMARY KEY AUTO_INCREMENT,
    class_name VARCHAR(50) UNIQUE NOT NULL,
    branch_id INT NOT NULL,
    year INT NOT NULL,
    semester INT NOT NULL,
    capacity INT DEFAULT 60,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (branch_id) REFERENCES branch(id) ON DELETE CASCADE
);

-- Faculty Table (Partial Access)
CREATE TABLE IF NOT EXISTS faculty (
    id INT PRIMARY KEY AUTO_INCREMENT,
    emp_id VARCHAR(50) UNIQUE NOT NULL,
    name VARCHAR(100) NOT NULL,
    subject VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    password VARCHAR(50) NOT NULL,
    role VARCHAR(20) DEFAULT 'FACULTY',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Faculty-Class Mapping (Which classes does each faculty teach)
CREATE TABLE IF NOT EXISTS faculty_class (
    id INT PRIMARY KEY AUTO_INCREMENT,
    faculty_id INT NOT NULL,
    class_id INT NOT NULL,
    assigned_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (faculty_id) REFERENCES faculty(id) ON DELETE CASCADE,
    FOREIGN KEY (class_id) REFERENCES class(id) ON DELETE CASCADE,
    UNIQUE KEY unique_faculty_class (faculty_id, class_id)
);

-- Student Table (Limited Access)
CREATE TABLE IF NOT EXISTS student (
    id INT PRIMARY KEY AUTO_INCREMENT,
    roll_number VARCHAR(50) UNIQUE NOT NULL,
    name VARCHAR(100) NOT NULL,
    class_id INT NOT NULL,
    email VARCHAR(100) NOT NULL,
    password VARCHAR(50) NOT NULL,
    role VARCHAR(20) DEFAULT 'STUDENT',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (class_id) REFERENCES class(id) ON DELETE CASCADE
);

-- Attendance Table
CREATE TABLE IF NOT EXISTS attendance (
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    class_id INT NOT NULL,
    faculty_id INT,
    attendance_date DATE NOT NULL,
    status VARCHAR(20) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES student(id) ON DELETE CASCADE,
    FOREIGN KEY (class_id) REFERENCES class(id) ON DELETE CASCADE,
    FOREIGN KEY (faculty_id) REFERENCES faculty(id) ON DELETE SET NULL
);

-- Insert Sample Data

-- Admin (Full System Access)
INSERT INTO admin (admin_id, name, email, password) VALUES 
('ADMIN001', 'Dr. Rajesh Kumar', 'admin@college.edu', 'admin123');

-- Branches
INSERT INTO branch (branch_code, branch_name, department_head) VALUES 
('CS', 'Computer Science & Engineering', 'Prof. Rajesh Patel'),
('EC', 'Electronics & Communication', 'Prof. Amrita Singh'),
('ME', 'Mechanical Engineering', 'Prof. Vikram Desai'),
('CE', 'Civil Engineering', 'Prof. Neha Sharma');

-- Classes (Branch-wise, Year and Semester wise)
INSERT INTO class (class_name, branch_id, year, semester, capacity) VALUES 
-- Computer Science
('CS1', 1, 1, 1, 60),
('CS2', 1, 1, 2, 60),
('CS3', 1, 2, 3, 55),
('CS4', 1, 2, 4, 55),
-- Electronics
('EC1', 2, 1, 1, 50),
('EC2', 2, 1, 2, 50),
('EC3', 2, 2, 3, 48),
-- Mechanical
('ME1', 3, 1, 1, 45),
('ME2', 3, 1, 2, 45),
-- Civil
('CE1', 4, 1, 1, 40),
('CE2', 4, 1, 2, 40);

-- Faculty (Can access only assigned classes)
INSERT INTO faculty (emp_id, name, subject, email, password) VALUES 
('FAC001', 'Dr. Arun Patel', 'Data Structures', 'arun@college.edu', 'faculty123'),
('FAC002', 'Ms. Priya Singh', 'Web Development', 'priya@college.edu', 'faculty123'),
('FAC003', 'Mr. Rohit Sharma', 'Digital Electronics', 'rohit@college.edu', 'faculty123'),
('FAC004', 'Dr. Meera Desai', 'Thermodynamics', 'meera@college.edu', 'faculty123');

-- Faculty to Class Assignments (Each faculty teaches specific classes)
INSERT INTO faculty_class (faculty_id, class_id) VALUES 
(1, 1), (1, 2),  -- FAC001 teaches CS1, CS2
(2, 3), (2, 4),  -- FAC002 teaches CS3, CS4
(3, 5), (3, 6),  -- FAC003 teaches EC1, EC2
(4, 8), (4, 9);  -- FAC004 teaches ME1, ME2

-- Students (Can only view their own data)
INSERT INTO student (roll_number, name, class_id, email, password) VALUES 
-- CS1 Students
('STU001', 'Aarav Kumar', 1, 'aarav@student.edu', 'student123'),
('STU002', 'Bhavna Singh', 1, 'bhavna@student.edu', 'student123'),
('STU003', 'Chirag Patel', 1, 'chirag@student.edu', 'student123'),
-- EC1 Students
('STU004', 'Diana Sharma', 5, 'diana@student.edu', 'student123'),
('STU005', 'Ethan Gupta', 5, 'ethan@student.edu', 'student123');

-- Sample Attendance Records (Faculty marking)
INSERT INTO attendance (student_id, class_id, faculty_id, attendance_date, status) VALUES 
(1, 1, 1, '2026-02-10', 'Present'),
(1, 1, 1, '2026-02-11', 'Present'),
(2, 1, 1, '2026-02-10', 'Absent'),
(2, 1, 1, '2026-02-11', 'Present'),
(3, 1, 1, '2026-02-10', 'Leave'),
(3, 1, 1, '2026-02-11', 'Present'),
(4, 5, 3, '2026-02-10', 'Present'),
(5, 5, 3, '2026-02-10', 'Present');
