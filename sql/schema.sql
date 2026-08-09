-- ============================================================
-- Student Management System - Database Schema
-- ============================================================

CREATE DATABASE IF NOT EXISTS student_management_system;
USE student_management_system;

DROP TABLE IF EXISTS marks;
DROP TABLE IF EXISTS attendance;
DROP TABLE IF EXISTS enrollments;
DROP TABLE IF EXISTS courses;
DROP TABLE IF EXISTS students;

CREATE TABLE students (
    student_id  INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    email       VARCHAR(100) NOT NULL UNIQUE,
    phone       VARCHAR(15),
    address     VARCHAR(255)
);

CREATE TABLE courses (
    course_id        INT AUTO_INCREMENT PRIMARY KEY,
    course_name      VARCHAR(100) NOT NULL,
    duration_months  INT,
    fee              DECIMAL(10,2)
);

CREATE TABLE enrollments (
    enrollment_id    INT AUTO_INCREMENT PRIMARY KEY,
    student_id       INT,
    course_id        INT,
    enrollment_date  DATE,
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (course_id)  REFERENCES courses(course_id)
);

CREATE TABLE attendance (
    attendance_id    INT AUTO_INCREMENT PRIMARY KEY,
    student_id       INT,
    course_id        INT,
    attendance_date  DATE,
    status           VARCHAR(10)     -- 'Present' or 'Absent'
    ,
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (course_id)  REFERENCES courses(course_id)
);

CREATE TABLE marks (
    mark_id         INT AUTO_INCREMENT PRIMARY KEY,
    student_id      INT,
    course_id       INT,
    exam_name       VARCHAR(50),
    marks_obtained  DECIMAL(5,2),
    max_marks       DECIMAL(5,2),
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (course_id)  REFERENCES courses(course_id)
);

-- sample data
INSERT INTO courses (course_name, duration_months, fee) VALUES
('Java Programming', 3, 15000),
('Python Basics', 4, 20000),
('Web Development', 6, 25000);
