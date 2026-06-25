# Student Registration Portal

A web-based Student Registration Portal developed using Java, JSP/Servlets, JDBC, and MySQL. The application allows students to register, log in, and manage their profile information.

## Technologies Used
- Java
- JSP & Servlets
- JDBC
- MySQL
- Apache Tomcat
- Eclipse IDE

## Features
- Student Registration
- Student Login
- View Profile
- Update Profile
- Session Management
- Database Integration with JDBC

## Database Setup

```sql
CREATE DATABASE student_portal;

USE student_portal;

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    password VARCHAR(100),
    course VARCHAR(100),
    phone VARCHAR(15)
);
