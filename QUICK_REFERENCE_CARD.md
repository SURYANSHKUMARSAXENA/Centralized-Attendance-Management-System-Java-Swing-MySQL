# QUICK REFERENCE CARD

## Application Launch

### Windows
```
Double-click: CompileAndRun.bat
```

### Mac/Linux
```
Terminal: bash run.sh
Or: chmod +x run.sh && ./run.sh
```

---

## Login Credentials

| Role    | Username | Password   | Access Level |
|---------|----------|-----------|---|
| Admin   | ADMIN001 | admin123  | Full System |
| Faculty | FAC001   | faculty123| Classes & Attendance |
| Student | STU001   | student123| Own Records |

---

## Admin Shortcuts

| Action | Steps |
|--------|-------|
| Add Student | Tab: Manage Students → Add Student → Fill Form → Save |
| Delete Student | Tab: Manage Students → Select Row → Delete Student → Confirm |
| View All Attendance | Tab: View Attendance → Displays all records |
| Refresh Data | Click Refresh button on any tab |
| Logout | Click Logout button |

---

## Faculty Shortcuts

| Action | Steps |
|--------|-------|
| Mark Attendance | 1. Select Class 2. Select Student 3. Select Status 4. Mark Attendance |
| View Records | Click "View All Records" button |
| Switch Class | Class dropdown → Select different class |
| Logout | Click Logout button |

---

## Student Shortcuts

| Action | Steps |
|--------|-------|
| View Attendance | Data loads automatically on dashboard |
| Check Statistics | See Present/Absent/Leave in green/red/yellow boxes |
| View Details | Scroll down to see detailed attendance table |
| Logout | Click Logout button |

---

## Database Configuration

**File:** `src/ams/db/DBConnection.java`

```java
// Line 6-9
private static final String URL = "jdbc:mysql://localhost:3306/ams_db";
private static final String USER = "root";
private static final String PASSWORD = "root";
```

**To Change Database:**

1. Open DBConnection.java
2. Modify URL (if different host/port)
3. Modify USER (if different MySQL user)
4. Modify PASSWORD (if different MySQL password)
5. Save file
6. Recompile application

---

## File Locations

```
PRO/
├── Java Source Code
│   └── src/ams/.../*.java
├── Database Script
│   └── database_setup.sql
├── Launch Scripts
│   ├── CompileAndRun.bat (Windows)
│   └── run.sh (Linux/Mac)
├── MySQL Driver
│   └── lib/mysql-connector-java-8.0.33.jar
└── Documentation
    ├── README.md
    ├── QUICK_START.md
    ├── USER_MANUAL.md
    └── TECHNICAL_DOCUMENTATION.md
```

---

## Common Database Commands

```bash
# Check if database exists
mysql -u root -p -e "SHOW DATABASES;"

# Create database (if not exists)
mysql -u root -p -e "CREATE DATABASE ams_db;"

# Run setup script
mysql -u root -p ams_db < database_setup.sql

# Check tables
mysql -u root -p -e "USE ams_db; SHOW TABLES;"

# View student records
mysql -u root -p -e "USE ams_db; SELECT * FROM student;"

# Count students
mysql -u root -p -e "USE ams_db; SELECT COUNT(*) FROM student;"

# Backup database
mysqldump -u root -p ams_db > backup.sql

# Restore database
mysql -u root -p ams_db < backup.sql
```

---

## Attendance Status Codes

| Status | Meaning | Color | Count As |
|--------|---------|-------|----------|
| Present | Student attended | Green | Present |
| Absent | Student did not attend | Red | Absent |
| Leave | Student on approved leave | Yellow | Leave |

---

## Error Messages & Solutions

| Error | Cause | Solution |
|-------|-------|----------|
| Cannot connect to database | MySQL not running | Start MySQL server |
| Access denied for user | Wrong password | Check credentials in DBConnection.java |
| Database 'ams_db' doesn't exist | Setup not run | Execute database_setup.sql |
| Driver not found | MySQL JAR missing | Download JAR to lib folder |
| Port 3306 in use | Another MySQL instance | Change port or stop the other |

---

## System Requirements Check

```bash
# Check Java version
java -version

# Check if Java compiler is available
javac -version

# Check if MySQL is running (Windows)
netstat -an | findstr :3306

# Check if MySQL is running (Mac/Linux)
netstat -an | grep 3306
```

---

## Class Digram (Simplified)

```
┌─────────────────┐
│  LoginFrame     │
│  (Entry Point)  │
└────────┬────────┘
         │
         ├──→ ┌──────────────┐
         │    │  AdminDash   │
         │    └──────────────┘
         │
         ├──→ ┌──────────────┐
         │    │ FacultyDash  │
         │    └──────────────┘
         │
         └──→ ┌──────────────┐
              │ StudentDash  │
              └──────────────┘

    DBConnection ←→ MySQL Database
```

---

## Keyboard Shortcuts (Standard)

| Key | Action |
|-----|--------|
| Tab | Move to next field |
| Shift+Tab | Move to previous field |
| Enter | Submit form / Click button |
| Escape | Close dialog (if applicable) |
| Alt+F4 | Close application |

---

## Performance Tips

1. **Faster Compilation:**
   - All .class files compile together
   - First run takes longer than subsequent runs

2. **Faster Queries:**
   - Search by Roll Number (indexed)
   - Use class filter when viewing attendance

3. **System Performance:**
   - Close other applications
   - Ensure 2GB RAM available
   - Use SSD for faster access

---

## Useful MySQL Queries

```sql
-- Count all students
SELECT COUNT(*) FROM student;

-- Count all faculty
SELECT COUNT(*) FROM faculty;

-- Get attendance summary
SELECT class_name, status, COUNT(*) FROM attendance GROUP BY class_name, status;

-- Find student by name
SELECT * FROM student WHERE name LIKE '%John%';

-- Delete all attendance for a student
DELETE FROM attendance WHERE student_id = 1;

-- Get attendance for specific date
SELECT * FROM attendance WHERE attendance_date = '2026-02-10';

-- Attendance percentage for a student
SELECT student_id, 
       COUNT(*) as total_days,
       SUM(CASE WHEN status='Present' THEN 1 ELSE 0 END) as present_days,
       ROUND(SUM(CASE WHEN status='Present' THEN 1 ELSE 0 END) / COUNT(*) * 100, 2) as percentage
FROM attendance 
GROUP BY student_id;
```

---

## Support Resources

| Resource | Purpose |
|----------|---------|
| README.md | Project overview & features |
| QUICK_START.md | Step-by-step setup guide |
| USER_MANUAL.md | How to use the system |
| TECHNICAL_DOCUMENTATION.md | Code structure & architecture |
| INSTALLATION_CHECKLIST.md | Pre-installation verification |
| QUICK_REFERENCE_CARD.md | This file - Quick lookup |

---

## FAQ - Top 5

**Q1: How do I add a new student?**
A: Login as Admin → Go to "Manage Students" tab → Click "Add Student" → Fill form → Save

**Q2: How do I mark attendance?**
A: Login as Faculty → Select class → Select student → Select status → Click "Mark Attendance"

**Q3: How do I check my attendance?**
A: Login as Student → Dashboard shows your attendance statistics and detailed records

**Q4: Where do I put the MySQL driver?**
A: Download mysql-connector-java-8.0.33.jar → Place in lib folder → Restart application

**Q5: What if I forget my password?**
A: Contact your administrator. They can delete your account and create a new one.

---

## Getting Started (30 seconds)

```
1. Install Java & MySQL
2. Run: database_setup.sql
3. Download & place: mysql-connector-java-8.0.33.jar in lib/
4. Run: CompileAndRun.bat (Windows) or run.sh (Linux/Mac)
5. Login with: ADMIN001 / admin123
6. Done! System is ready to use
```

---

**Version:** 1.0  
**Last Updated:** February 2026  
**Print This Page:** Ctrl+P for quick reference at your desk

---
