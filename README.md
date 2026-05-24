# Hospital Management System

## Project Description
The Hospital Management System is a Java-based desktop application developed using Java Swing and JDBC.  
It helps hospitals manage patient records digitally with features like patient registration, appointment handling, billing, and medical record storage.

This project uses:
- Java Swing for GUI
- MySQL Database
- JDBC Connectivity
- OOP Concepts like Inheritance and Collections

---

# Features

- Patient Registration
- Doctor Appointment Booking
- Billing Management
- Medical Record Storage
- View Patient Details
- Database Connectivity using JDBC
- User-Friendly GUI Interface

---

# Software Requirements

## Hardware Requirements
- Processor: Intel i3 or above
- RAM: 4 GB minimum
- Storage: 500 MB free space

## Software Requirements
- Java JDK 8 or above
- MySQL Server
- VS Code / Eclipse / NetBeans
- MySQL Connector/J (JDBC Driver)

---

# Technologies Used

- Java
- Swing
- JDBC
- MySQL
- OOP Concepts

---

# Database Setup

Run the following SQL commands in MySQL:

```sql
CREATE DATABASE hospitaldb;

USE hospitaldb;

CREATE TABLE patients (
    patient_id INT PRIMARY KEY,
    name VARCHAR(50),
    age INT,
    disease VARCHAR(100)
);
```

---

# Steps to Run the Project

## Step 1: Install Required Software

Install the following software:
- Java JDK
- MySQL Server
- VS Code or Eclipse IDE

---

## Step 2: Download JDBC Driver

Download MySQL Connector/J from the official MySQL website.

Extract the ZIP file and copy the `.jar` file into the `lib` folder of the project.

Example:

```text
lib/mysql-connector-j-9.7.0.jar
```

---

## Step 3: Open Project in VS Code

Open the project folder:

```text
HospitalManagementSystem
```

using VS Code.

---

## Step 4: Configure JDBC Driver

1. Press `Ctrl + Shift + P`
2. Search:
   ```text
   Java: Configure Classpath
   ```
3. Click:
   ```text
   Add External JARs
   ```
4. Select the MySQL Connector `.jar` file from the `lib` folder.

---

## Step 5: Update Database Password

Inside the Java code, update the MySQL password:

```java
con = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/hospitaldb",
    "root",
    "your_password");
```

Replace:

```text
your_password
```

with your MySQL password.

---

## Step 6: Compile the Project

Open terminal in VS Code and run:

```bash
javac HospitalManagementSystem.java
```

---

## Step 7: Run the Project

Run the project using:

```bash
java HospitalManagementSystem
```

---

# Project Structure

```text
HospitalManagementSystem
│
├── HospitalManagementSystem.java
│
├── lib
│   └── mysql-connector-j-9.7.0.jar
│
└── README.md
```

---

# Output

The application provides:
- Patient Registration Form
- Add Patient Feature
- View Patients Feature
- Database Storage using MySQL

---

# Screenshots

## Main GUI
(Add screenshot here)

## Database Table
(Add screenshot here)

---

# Future Enhancements

- Admin Login System
- Doctor Management
- Online Appointment Booking
- Pharmacy Module
- Report Generation

---

# Author

Sathwikareddy Kothagadi
