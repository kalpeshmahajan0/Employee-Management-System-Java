# Employee Management System

A console-based Employee Management System developed using **Core Java**, **JDBC**, and **MySQL**. The application performs CRUD (Create, Read, Update, Delete) operations on employee records using a layered architecture.

---

## Features

- Add Employee
- View All Employees
- Search Employee by ID
- Update Employee Salary
- Delete Employee
- Input Validation
- JDBC Connectivity
- MySQL Database Integration
- DAO Layer Architecture

---

## Technologies Used

- Java 21
- JDBC
- MySQL
- Eclipse IDE
- Git
- GitHub

---

## Project Structure

```
EmployeeManagementSystem
│
├── src
│   ├── dao
│   │     EmployeeDAO.java
│   │
│   ├── main
│   │     Main.java
│   │     TestConnection.java
│   │
│   ├── model
│   │     Employee.java
│   │
│   ├── service
│   │     EmployeeService.java
│   │
│   ├── util
│   │     DBConnection.java
│   │
│   └── exception
│         DuplicateEmployeeException.java
│         EmployeeNotFoundException.java
│
└── README.md
```

---

## Database

**Database Name**

```
employee_db
```

**Table Name**

```
employee
```

### Table Structure

| Column | Data Type |
|----------|-----------|
| employee_id | INT |
| employee_name | VARCHAR(100) |
| department | VARCHAR(50) |
| salary | DOUBLE |
| email | VARCHAR(100) |
| phone_number | VARCHAR(15) |

---

## How to Run

1. Clone the repository.
2. Open the project in Eclipse IDE.
3. Add the MySQL JDBC Driver.
4. Create the `employee_db` database.
5. Create the `employee` table.
6. Update your database username and password in `DBConnection.java`.
7. Run `Main.java`.

---

## Sample Menu

```
========== Employee Management System ==========
1. Add Employee
2. View All Employees
3. Search Employee by ID
4. Update Employee Salary
5. Delete Employee
6. Exit
```

---

## Project Highlights

- Layered Architecture (DAO, Service, Model)
- Reusable Database Connection Utility
- CRUD Operations using JDBC
- Input Validation
- Clean and Modular Code
- JavaDoc Documentation

---

## Future Enhancements

- Spring Boot
- Hibernate / JPA
- REST APIs
- User Authentication
- Logging
- JUnit Testing
- React Frontend

---

## Author

**Kalpesh Mahajan**

Computer Engineering Student

Savitribai Phule Pune University

GitHub: *(Add your GitHub profile link here)*

LinkedIn: *(Add your LinkedIn profile link here)*