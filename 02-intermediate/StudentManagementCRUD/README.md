# Student Management System (CRUD)

A simple **Student Management System** developed using **Java, JDBC, and MySQL**. This project demonstrates basic CRUD (Create, Read, Update, Delete) operations by connecting a Java application to a MySQL database using JDBC.

---

## Technologies Used

- Java
- JDBC (Java Database Connectivity)
- MySQL
- SQL
- PreparedStatement
- Eclipse / IntelliJ IDEA / VS Code

---

## Project Structure

```
StudentManagement/
│── DBConnection.java
│── Student.java
│── StudentDAO.java
│── Main.java
```

---

## Database Setup

### Step 1: Create Database

```sql
CREATE DATABASE studentdb;
```

### Step 2: Use Database

```sql
USE studentdb;
```

### Step 3: Create Table

```sql
CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    age INT,
    course VARCHAR(100)
);
```

---

## Configure Database Connection

Open **DBConnection.java** and update your MySQL credentials.

```java
private static final String URL = "jdbc:mysql://localhost:3306/studentdb";
private static final String USER = "root";
private static final String PASSWORD = "your_password";
```

---

## JDBC Driver

Download and add the **MySQL Connector/J** JAR to your project.

Example:
- mysql-connector-j-8.x.x.jar

---

## Features

- Add Student
- View All Students
- Update Student Details
- Delete Student
- Menu-Driven Console Application
- Uses PreparedStatement for SQL queries
- Simple JDBC Database Connection

---

## CRUD Operations

### Create

Insert a new student into the database.

### Read

Display all student records.

### Update

Modify student details using the student ID.

### Delete

Remove a student record using the student ID.

---

## How to Run

1. Clone or download the project.
2. Create the MySQL database and table.
3. Add the MySQL JDBC Driver to your project.
4. Update the database username and password in `DBConnection.java`.
5. Compile all Java files.
6. Run `Main.java`.

---

## Sample Menu

```
===== Student Management System =====

1. Add Student
2. View Students
3. Update Student
4. Delete Student
5. Exit

Enter Choice:
```

---

## Sample Output

### Add Student

```
Enter Name : Aarti Gore
Enter Age : 21
Enter Course : E&TC

Student Added Successfully
```

### View Students

```
ID : 1
Name : Aarti Gore
Age : 21
Course : E&TC
```

### Update Student

```
Student Updated Successfully
```

### Delete Student

```
Student Deleted Successfully
```

---

## Learning Objectives

This project helps in understanding:

- JDBC Architecture
- MySQL Database Connectivity
- SQL Queries from Java
- PreparedStatement
- CRUD Operations
- Object-Oriented Programming (OOP)
- Exception Handling

---

## Future Improvements

- Search Student by ID
- Search Student by Name
- Input Validation
- Login Authentication
- GUI using Java Swing or JavaFX
- Maven Project Structure
- Logging Support

---

## Author

Developed as a Java JDBC CRUD project for learning database connectivity and SQL operations.
