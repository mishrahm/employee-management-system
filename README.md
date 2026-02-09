# Employee Management System

A **console-based Java application** demonstrating a **clean layered architecture**
using **JDBC**, **DAO pattern**, and **Service layer**.  
This project is built to strengthen **core backend concepts** before moving to
frameworks like Spring Boot.

---

## 🏗️ Architecture Overview

The application follows a **layered architecture**:

UI (MainApp / Console)
↓
Service Layer (Business Logic & Validation)
↓
DAO Layer (JDBC & SQL)
↓
MySQL Database


### Why this architecture?
- Separation of concerns
- Easy maintenance and scalability
- Spring Boot migration ready
- Industry-standard backend design

---

## 🧩 Project Structure

### Model Layer
- `Employee`
  - Fields: `empId`, `name`, `department`, `salary`

### DAO Layer
- `EmployeeDAO` (interface)
- `EmployeeDAOImpl` (JDBC implementation)
- Uses `PreparedStatement` and `try-with-resources`
- Contains **no business logic** and **no user interaction**

### Service Layer
- `EmployeeService` (interface)
- `EmployeeServiceImpl`
- Performs input validation
- Handles business logic
- Throws custom exceptions

### Exception Handling
- `EmployeeNotFoundException`
  - Custom runtime exception
  - Represents business-level errors

### UI Layer
- `MainApp`
- Menu-driven console application
- Uses `Scanner` for user input
- Handles exceptions gracefully
- Contains no SQL or JDBC code

---

## ⚙️ Features

- Add Employee
- View All Employees
- View Employee By ID
- Update Employee Salary
- Delete Employee (with confirmation)
- Input validation
- Custom exception handling
- Clean exit handling

---

## 🛠️ Tech Stack

- Java
- JDBC
- MySQL
- Maven
- Spring Tool Suite (STS)
- Git & GitHub

---

## 🗄️ Database Schema

```sql
CREATE DATABASE employee_db_dao;

USE employee_db_dao;

CREATE TABLE employee (
    emp_id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(50),
    salary DOUBLE
);


▶️ How to Run

Clone the repository
Import the project as a Maven Project in STS / Eclipse
Configure MySQL credentials in DBUtil
Ensure MySQL service is running
Run MainApp.java
Use the menu to perform CRUD operations

🔮 Future Enhancements

Transaction management (commit / rollback)
Salary audit and history tracking
Stored procedures using CallableStatement
Spring Boot migration (REST APIs)
Connection pooling (HikariCP)

🎯 Learning Outcomes

This project demonstrates:
DAO pattern in real applications
Layered architecture principles
JDBC best practices
Proper exception handling
Clean Git commit workflow
Backend system design fundamentals

👤 Author

Hemant Mishra
Backend & Full Stack Development Learner





















