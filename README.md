# Centralized Attendance Management System

## Project Overview
A comprehensive Windows application software for managing, tracking, and recording student attendance in educational institutions.

## Features

### Admin Module
- Manage Students (Add, Update, Delete)
- Manage Faculty Members (Add, Update, Delete)
- View All Attendance Records
- System Administration

### Faculty Module
- Select Class and Students
- Mark Daily Attendance
- View Attendance Records for Classes
- Monitor Student Attendance Status

### Student Module
- View Personal Profile
- Check Attendance Records
- View Attendance Statistics (Present, Absent, Leave)
- Download Attendance Report

## System Requirements
- Java JDK 8 or Higher
- MySQL Server 5.7 or Higher
- Windows OS (XP/7/8/10/11)
- 2GB RAM Minimum
- 100MB Disk Space

## Installation & Setup

### 1. Database Setup
- Open MySQL Command Line or MySQL Workbench
- Execute the database setup script: `database_setup.sql`
- This will create the database and sample data

### Database Configuration
The application is configured to connect to:
- **Host:** localhost
- **Port:** 3306
- **Database:** ams_db
- **User:** root
- **Password:** root

### 2. Java Setup
- Ensure Java JDK is installed
- Add MySQL JDBC Driver (mysql-connector-java-8.x.x.jar) to the classpath
- Or place the JAR file in a `lib` folder in the project directory

### 3. Compile and Run
```bash
# Navigate to the src directory
cd src

# Compile all Java files
javac -cp ".:../lib/mysql-connector-java-8.0.33.jar" ams/ui/LoginFrame.java

# Run the application
java -cp ".:../lib/mysql-connector-java-8.0.33.jar" ams.ui.LoginFrame
```

## Default Login Credentials

### Admin Login
- **Username:** ADMIN001
- **Password:** admin123

### Faculty Login
- **Username:** FAC001
- **Password:** faculty123

### Student Login
- **Username:** STU001
- **Password:** student123

## Project Structure
```
PRO/
├── src/
│   └── ams/
│       ├── db/
│       │   └── DBConnection.java
│       ├── model/
│       │   ├── Admin.java
│       │   ├── Faculty.java
│       │   ├── Student.java
│       │   └── Attendance.java
│       ├── ui/
│       │   └── LoginFrame.java
│       └── modules/
│           ├── admin/
│           │   ├── AdminDashboard.java
│           │   ├── AddStudentFrame.java
│           │   └── AddFacultyFrame.java
│           ├── faculty/
│           │   └── FacultyDashboard.java
│           └── student/
│               └── StudentDashboard.java
├── lib/
│   └── mysql-connector-java-8.0.33.jar (download separately)
└── database_setup.sql
```

## Usage Guide

### Admin Dashboard
1. Login with Admin credentials
2. Navigate through tabs:
   - **Manage Students:** Add, update, or delete student records
   - **Manage Faculty:** Manage faculty members
   - **View Attendance:** Monitor all attendance records

### Faculty Dashboard
1. Login with Faculty credentials
2. Select a class from the dropdown
3. Choose a student to mark attendance
4. Select attendance status (Present, Absent, Leave)
5. Click "Mark Attendance" to save
6. View all records using "View All Records" button

### Student Dashboard
1. Login with Student credentials
2. View personal profile information
3. Check attendance records in the table
4. View attendance statistics (Present, Absent, Leave counts)

## Key Features Implemented
- ✅ Secure Login System
- ✅ Role-based Access (Admin, Faculty, Student)
- ✅ Student Management
- ✅ Faculty Management
- ✅ Attendance Marking
- ✅ Attendance Tracking
- ✅ Data Persistence with MySQL
- ✅ User-friendly GUI with Java Swing
- ✅ Real-time Data Updates

## Technology Stack
- **Language:** Java
- **GUI Framework:** Java Swing
- **Database:** MySQL
- **JDBC Driver:** MySQL Connector/J

## Troubleshooting

### Connection Error
- Ensure MySQL server is running
- Check database credentials in `DBConnection.java`
- Verify the MySQL driver JAR is in the classpath

### Database Not Found
- Run the `database_setup.sql` script in MySQL
- Check if database 'ams_db' is created

### Compilation Error
- Ensure Java JDK is installed correctly
- Add MySQL JDBC driver to classpath
- Use full class paths during compilation

## Future Enhancements
- Email notifications for attendance
- Attendance reports in PDF format
- SMS alerts for low attendance
- Web-based interface
- Mobile app integration
- Advanced analytics and reporting

## Author
root

## License
This project is provided as-is for educational purposes.
