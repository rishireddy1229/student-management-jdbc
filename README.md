# Student Management System

## Overview

This project is a **Student Management System** designed to manage student records using **CRUD operations (Create, Read, Update, Delete)**. It was initially developed as a **JDBC-based Java application** and later enhanced into a **full-stack web application** with a modern UI.

---

## Project Structure

```
student-management-system/
│
├── jdbc-cli/        → Core Java JDBC application 
├── backend-api/     → Node.js + Express REST API
├── frontend/        → Angular UI (Dashboard)
```

---

## Features

### Core (JDBC Application)

* Add new students
* View all students
* Update student details
* Delete student records
* Search student by ID
* Uses **PreparedStatement** to prevent SQL injection
* Menu-driven **Command Line Interface (CLI)**

---

### Full-Stack Enhancement

* Modern **Angular dashboard UI**
* REST API built with **Node.js + Express**
* MySQL database integration
* Real-time CRUD operations from UI
* Edit, Update, Delete directly from dashboard
* Clean and responsive design

---

## Technologies Used

### Backend (Core Assignment)

* Java
* JDBC (Java Database Connectivity)
* MySQL
* SQL (INSERT, UPDATE, DELETE, SELECT)
* PreparedStatement

### Full-Stack Extension

* Angular (Frontend)
* Node.js + Express (Backend API)
* MySQL (Database)
* REST APIs

---

## Setup Instructions

### 🔹 1. Database Setup (MySQL)

```sql
CREATE DATABASE studentdb;

USE studentdb;

CREATE TABLE students (
  id INT PRIMARY KEY,
  name VARCHAR(100),
  rollno VARCHAR(50),
  phone BIGINT,
  email VARCHAR(100),
  branch VARCHAR(50)
);
```

---

### 🔹 2. Run JDBC CLI Application

```bash
cd jdbc-cli

javac -cp ".;lib/mysql-connector-j-9.5.0.jar" *.java
java -cp ".;lib/mysql-connector-j-9.5.0.jar" Main
```

---

### 🔹 3. Run Backend API

```bash
cd backend-api

npm install
node index.js
```

Server runs at:

```
http://localhost:5000
```

---

### 🔹 4. Run Angular Frontend

```bash
cd frontend

npm install
ng serve
```

Open:

```
http://localhost:4200
```

---

### 🔐 Configuration Note

For security reasons, database credentials are not included in this repository.

In the backend configuration (`index.js`), replace the following placeholders with your local database credentials:

```javascript
user: 'Your_Username',
password: 'Your_Password'
```

---

### ⚠️ Important

* Ensure your MySQL server is running locally
* Update the credentials based on your setup before running the project
* The application connects to a local database (`localhost`), so no external URLs or sensitive data are exposed

---

This approach ensures that no sensitive information is shared publicly while keeping the project easy to configure and run.

---

## UI Preview

* Dashboard interface for managing students
* Add, Edit, Update, Delete operations
* Clean card-based layout
<img width="993" height="826" alt="image" src="https://github.com/user-attachments/assets/02807913-594b-4b5e-818a-6c01a069d970" />
---

## Key Concepts Learned

* JDBC connectivity and SQL execution from Java
* PreparedStatement for secure database operations
* ResultSet handling and data retrieval
* REST API design with Node.js
* Angular component-based UI development
* Full-stack integration (Frontend ↔ Backend ↔ Database)

---

## Notes

* The **JDBC CLI application** is the primary implementation for the assignment.
* The **Angular + Node.js UI** is an additional enhancement for better usability and demonstration of full-stack skills.

---

## Author

* Developed as part of academic coursework 

---
