# INSTALLATION CHECKLIST

Complete this checklist to ensure proper setup of the Attendance Management System.

## Pre-Installation Requirements

- [ ] Windows XP or higher / Linux / Mac OS
- [ ] 2GB RAM available
- [ ] 100MB disk space available
- [ ] Administrator access on the computer

## Installation Steps

### 1. Java Installation
- [ ] Download Java JDK 8+ from https://www.oracle.com/java/technologies/downloads/
- [ ] Install Java with default settings
- [ ] Verify installation: Open Command Prompt and run `java -version`
- [ ] Verify JDK installation: Run `javac -version`

### 2. MySQL Installation
- [ ] Download MySQL Server from https://dev.mysql.com/downloads/mysql/
- [ ] Install MySQL with these settings:
  - [ ] Setup MySQL Server as Windows Service (if on Windows)
  - [ ] Default port: 3306
  - [ ] Set root password (or use: root)
  - [ ] Configure MySQL to start automatically
  - [ ] Complete the installation
- [ ] Verify MySQL is running:
  - [ ] Windows: Services (services.msc) should show MySQL running
  - [ ] Linux: `sudo systemctl status mysql` should show active
  - [ ] Mac: System Preferences > MySQL > MySQL Server should be running

### 3. Database Setup
- [ ] Open MySQL Command Line Client or MySQL Workbench
- [ ] Execute the database_setup.sql file:
  ```sql
  source database_setup.sql;
  ```
  Or copy-paste all contents from database_setup.sql and execute
- [ ] Verify database is created: `SHOW DATABASES;` should list ams_db
- [ ] Verify tables: `USE ams_db; SHOW TABLES;` should list:
  - [ ] admin
  - [ ] faculty
  - [ ] student
  - [ ] attendance

### 4. MySQL JDBC Driver Setup
- [ ] Create a `lib` folder in the PRO project directory (if not exists)
- [ ] Download mysql-connector-java-8.0.33.jar from:
  https://dev.mysql.com/downloads/connector/j/
- [ ] Place the JAR file in the `lib` folder
- [ ] Verify: The path should be `PRO/lib/mysql-connector-java-8.0.33.jar`

### 5. Project Verification
- [ ] Verify folder structure:
  ```
  PRO/
  ├── src/ams/...
  ├── lib/mysql-connector-java-8.0.33.jar
  ├── database_setup.sql
  ├── Run.bat (Windows)
  └── run.sh (Linux/Mac)
  ```

## First Run

### Windows:
- [ ] Double-click `CompileAndRun.bat` in the PRO folder
- [ ] Wait for compilation to complete
- [ ] Application window should open

### Linux/Mac:
- [ ] Open Terminal in the PRO folder
- [ ] Run: `chmod +x run.sh && ./run.sh`
- [ ] Application window should open

## Testing the Installation

### Test Admin Login:
- [ ] Username: ADMIN001
- [ ] Password: admin123
- [ ] Should open Admin Dashboard
- [ ] Test: Add a new student and verify it appears in the table

### Test Faculty Login:
- [ ] Username: FAC001
- [ ] Password: faculty123
- [ ] Should open Faculty Dashboard
- [ ] Test: Select a class and mark attendance for a student

### Test Student Login:
- [ ] Username: STU001
- [ ] Password: student123
- [ ] Should open Student Dashboard
- [ ] Test: View attendance records and statistics

## Troubleshooting Checklist

If you encounter issues, check the following:

### Java Related Issues:
- [ ] Java JDK is installed (not just JRE)
- [ ] JAVA_HOME environment variable is set
- [ ] `java -version` works in Command Prompt
- [ ] `javac -version` works in Command Prompt

### MySQL Related Issues:
- [ ] MySQL Server is running
  - [ ] Windows: Check Services (services.msc)
  - [ ] Linux: `sudo systemctl status mysql`
  - [ ] Mac: Check System Preferences
- [ ] MySQL port 3306 is accessible
- [ ] Root password is correct
- [ ] Can connect to MySQL: `mysql -u root -p`

### Database Related Issues:
- [ ] Database ams_db is created: `SHOW DATABASES;`
- [ ] All tables exist: `USE ams_db; SHOW TABLES;`
- [ ] Sample data is present: `SELECT * FROM student;`

### Driver Related Issues:
- [ ] mysql-connector-java-8.0.33.jar is in lib folder
- [ ] File name is exact (check for typos)
- [ ] JAR file is not corrupted (file size > 2MB)

### Compilation Related Issues:
- [ ] All .java files are in correct directories
- [ ] No syntax errors in source code
- [ ] Classpath includes the MySQL driver JAR

## Default Credentials for Testing

| Role    | Username | Password   |
|---------|----------|-----------|
| Admin   | ADMIN001 | admin123  |
| Faculty | FAC001   | faculty123|
| Student | STU001   | student123|

## Common Issues & Solutions

### "Cannot connect to database"
- Ensure MySQL Server is running
- Check root password configuration
- Verify ams_db database exists

### "MySQL JDBC driver not found"
- Download mysql-connector-java-8.0.33.jar
- Place it in the lib folder
- Restart the application

### "Port 3306 already in use"
- Another MySQL instance might be running
- Change MySQL port in my.ini (MySQL configuration)
- Update port in DBConnection.java if necessary

### "Permission denied" (Linux/Mac)
- Run with sudo: `sudo chmod +x run.sh`
- Or: `bash run.sh` (doesn't require execute permission)

## System Requirements Summary

| Component  | Requirement  | Recommended |
|-----------|-------------|------------|
| OS        | Windows/Linux/Mac | Windows 10+ |
| Java      | JDK 8+      | JDK 11+    |
| MySQL     | 5.7+        | 8.0+       |
| RAM       | 2GB         | 4GB+       |
| Disk      | 100MB       | 500MB+     |
| Network   | Optional    | For remote DB |

## Next Steps

1. [ ] Complete all installation checklist items
2. [ ] Run the application
3. [ ] Test all three modules
4. [ ] Create backups of database
5. [ ] Add your own students/faculty data

## Support

If issues persist:
- Check the README.md file for detailed documentation
- Review MYSQL_DRIVER_SETUP.md for driver installation
- See QUICK_START.md for quick troubleshooting
- Check the source code comments for implementation details

---
Last Updated: February 2026
