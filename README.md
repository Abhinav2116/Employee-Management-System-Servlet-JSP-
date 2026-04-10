# Employee Management System (EMS)

## 📌 Project Overview

The Employee Management System (EMS) is a web-based application developed using Java Servlets, JSP, and MySQL following the MVC architecture. It allows an admin to efficiently manage employee records with features like authentication, CRUD operations, search, sorting, and pagination.

---

## 🚀 Features

* 🔐 Admin Authentication & Session Management
* ➕ Add, ✏️ Update, ❌ Delete Employees
* 📋 View Employee List
* 🔍 Search Employees (by name/department)
* 🔃 Sorting (Name & Salary)
* 📄 Pagination for large data handling
* 🖼️ File Upload (Employee Photo)
* 📥 Export Data to CSV
* 📊 Dashboard for quick overview

---

## 🏗️ Tech Stack

* **Frontend:** HTML, Bootstrap (CSS Framework)
* **Backend:** Java Servlets, JSP
* **Database:** MySQL
* **Architecture:** MVC (Model-View-Controller)

---

## 📂 Project Structure

```
com.example.ems
 ├── dao          # Database operations
 ├── model        # Java classes (Employee)
 ├── servlet      # Controllers
 ├── service      # Business logic
 ├── util         # DB Connection
 ├── filter       # Authentication filter
```

---

## 🗄️ Database Setup

### Create Database

```sql
CREATE DATABASE ems_db;
USE ems_db;
```

### Employee Table

```sql
CREATE TABLE employee (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100),
    department VARCHAR(100),
    salary DOUBLE,
    phone VARCHAR(15),
    photo VARCHAR(255)
);
```

### Admin Table

```sql
CREATE TABLE admin (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50),
    password VARCHAR(50)
);
```

### Insert Admin

```sql
INSERT INTO admin(username, password)
VALUES ('admin', 'admin123');
```

---

## ▶️ How to Run

1. Clone the repository
2. Import project into Eclipse
3. Configure Apache Tomcat Server
4. Add MySQL database and tables
5. Update DB credentials in `DBConnection.java`
6. Run project on server

---

## 🔐 Login Credentials

```
Username: admin  
Password: admin123
```

---

## 🎯 Key Learnings

* Implemented MVC architecture in real-world project
* Hands-on experience with Servlets, JSP, and JDBC
* Learned session management and authentication
* Implemented pagination, search, and sorting

---

## 🚀 Future Improvements

* Password hashing for security
* Role-based access control
* REST API using Spring Boot
* Export to PDF feature

---

## 👨‍💻 Author

* Abhinav Mandlik
