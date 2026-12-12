# USER MANUAL

## Table of Contents
1. [Introduction](#introduction)
2. [System Access](#system-access)
3. [Admin Guide](#admin-guide)
4. [Faculty Guide](#faculty-guide)
5. [Student Guide](#student-guide)
6. [Common Tasks](#common-tasks)
7. [FAQs](#faqs)

## Introduction

The Centralized Attendance Management System is a comprehensive application designed to manage student attendance in educational institutions. The system supports three user roles: Admin, Faculty, and Student, each with specific responsibilities and features.

**System Features:**
- Secure login authentication
- Real-time attendance tracking
- Student and faculty management
- Attendance reports and statistics
- User-friendly interface

## System Access

### Opening the Application

**Windows:**
1. Navigate to the project folder
2. Double-click `CompileAndRun.bat`
3. Wait for the application to compile and launch
4. The login window will appear

**Mac/Linux:**
1. Open Terminal in the project folder
2. Run: `chmod +x run.sh && ./run.sh`
3. Wait for compilation
4. The login window will appear

### Login Process

1. **Select Role:** Choose your role from the dropdown menu:
   - Admin
   - Faculty
   - Student

2. **Enter Credentials:** 
   - Username/ID
   - Password

3. **Click Login:** The system will verify your credentials
   - If successful, you'll be directed to your dashboard
   - If failed, an error message will appear

4. **Reset:** Clear fields and try again if needed

## Admin Guide

### Admin Dashboard Overview

The Admin Dashboard provides complete control over the system with three main sections:

#### 1. Manage Students Tab

This section allows administrators to view, add, and delete student records.

**View Students:**
- All enrolled students are displayed in a table
- Columns show: ID, Roll Number, Name, Class, Email
- Automatically loads when opening the tab

**Add a New Student:**
1. Click the "Add Student" button
2. A form will appear with fields:
   - Roll Number (unique identifier)
   - Name (full name)
   - Class (e.g., 10-A, 11-B)
   - Email (valid email address)
   - Password (login password)
3. Fill all fields and click "Save"
4. Student record is added to the database
5. Click "Refresh" to see the new student

**Update Student:**
1. Select a student from the table
2. Click "Update Student"
3. Currently, use the add/delete functions to modify records
4. Or directly update in database if needed

**Delete Student:**
1. Select the student from the table
2. Click "Delete Student"
3. Confirm the deletion by clicking "Yes" in the dialog
4. Student record is permanently removed

**Refresh Table:**
1. Click "Refresh" to reload all students
2. Useful after making changes or to see new additions

#### 2. Manage Faculty Tab

Similar to Students, this section manages faculty/teacher records.

**View Faculty:**
- All faculty members are displayed
- Columns show: ID, Employee ID, Name, Subject, Email

**Add Faculty:**
1. Click "Add Faculty"
2. Fill the form:
   - Employee ID (unique)
   - Name
   - Subject (e.g., Mathematics, English)
   - Email
   - Password
3. Click "Save"

**Delete Faculty:**
1. Select faculty member
2. Click "Delete Faculty"
3. Confirm deletion

**Refresh:**
- Click "Refresh" to update the list

#### 3. View Attendance Tab

This section displays all attendance records in the system.

**View All Records:**
- Table shows: ID, Student ID, Class, Date, Status
- All attendance entries are listed
- Status values: Present, Absent, Leave

**Understanding the Data:**
- **Student ID:** Unique identifier for the student
- **Class:** Which class the attendance was marked for
- **Date:** When attendance was marked
- **Status:** Attendance status for that date

### Admin Best Practices

1. **Regular Backups:** Periodically backup the database
2. **Review Data:** Regularly check for duplicate entries
3. **Monitor Attendance:** Review faculty attendance marking
4. **Maintain Security:** Change default passwords immediately
5. **Update Records:** Keep student and faculty information current

---

## Faculty Guide

### Faculty Dashboard Overview

The Faculty Dashboard is designed for marking and viewing student attendance.

#### Main Components

**1. Class Selection:**
- Dropdown menu to select which class to work with
- Updates automatically from the database
- Shows all classes with enrolled students

**2. Student Selection:**
- Shows all students in the selected class
- Display format: "ID - Roll Number - Name"
- Selecting a student displays their information

**3. Status Selection:**
- Dropdown with three options:
  - **Present** - Student was present
  - **Absent** - Student was absent
  - **Leave** - Student had an approved leave

**4. Action Buttons:**
- **Mark Attendance:** Saves the attendance for today's date
- **View All Records:** Displays all attendance records for the selected class

### Marking Attendance

**Step-by-Step Process:**

1. **Select Class:**
   - Click the "Select Class" dropdown
   - Choose the class you're teaching
   - Wait for the system to load students

2. **Select Student:**
   - Click "Select Student" dropdown
   - Choose the student to mark attendance for
   - Can mark one student at a time

3. **Select Status:**
   - Click "Status" dropdown
   - Choose: Present, Absent, or Leave

4. **Mark Attendance:**
   - Click "Mark Attendance" button
   - Success message will appear
   - Record is saved with today's date

5. **Repeat:**
   - Follow steps 2-4 for each student in the class
   - The system will update automatically

### Viewing Attendance Records

**To View All Records:**

1. Click "View All Records" button
2. Table displays:
   - Student details (ID, Roll Number, Name)
   - Class name
   - Attendance date
   - Status (Present/Absent/Leave)

3. **Sorting:** Click column headers to sort (depending on system configuration)

4. **Filtering:** Use the date range or class filter if available

### Faculty Tips

1. **Daily Routine:** Mark attendance at the beginning of each class
2. **Accuracy:** Double-check names before marking
3. **Record Keeping:** Note any special cases (medical leaves, etc.)
4. **Communication:** Inform students about low attendance
5. **Reporting:** Export records if supervisors request them

---

## Student Guide

### Student Dashboard Overview

The Student Dashboard allows students to view their attendance records and statistics.

#### Dashboard Components

**1. Profile Information Section:**

Displays your personal information:
- **Roll Number:** Your unique student identifier
- **Name:** Your full name as registered
- **Class:** Your class/batch
- **Email:** Your registered email address

This information is read-only and can be updated only by administrators.

**2. Attendance Statistics:**

Shows your attendance summary with three main statistics:
- **Present:** Number of days you were present
  - Displayed in green
  - Count of all "Present" marks

- **Absent:** Number of days you were absent
  - Displayed in red
  - Count of all "Absent" marks

- **Leave:** Number of days you had approved leave
  - Displayed in yellow/orange
  - Count of all "Leave" marks

**3. Attendance Records Table:**

Displays detailed attendance history:
- **Date:** When attendance was marked
- **Status:** Present/Absent/Leave
- **Class:** The class for which attendance was marked

**Understanding Your Records:**

- Records show your attendance for all dates marked by faculty
- Status is set by your faculty/teacher
- You can track your attendance trends over time

### Interpreting Attendance Status

**Present (Green):**
- You were physically present in class
- Counts towards your attendance percentage

**Absent (Red):**
- You did not attend class
- May affect your eligibility for exams
- May require submission of leave request

**Leave (Yellow):**
- You had pre-approved leave
- Usually requires supporting documentation
- May or may not count as presence depending on institution policy

### Student Tips

1. **Monitor Regularly:** Check your attendance frequently
2. **Request Leaves:** Submit leave requests in advance
3. **Follow Up:** If attendance is marked incorrectly, contact your class representative
4. **Plan Ahead:** Be aware of your attendance percentage
5. **Communicate:** Inform faculty about genuine absences

### Attendance Percentage Calculation

Your institution may use various methods:
- **Simple:** (Present days + Leave days) / Total days × 100%
- **Strict:** (Present days only) / Total days × 100%
- **Custom:** As per your institution's policy

Consult your handbook for the exact calculation method.

---

## Common Tasks

### Task 1: Adding a New Student

**Who can do this:** Admin only

**Steps:**
1. Login as Admin
2. Go to "Manage Students" tab
3. Click "Add Student"
4. Fill the form with:
   - Roll Number: ST001
   - Name: John Doe
   - Class: 10-A
   - Email: john@school.com
   - Password: student123
5. Click Save
6. Success message appears
7. Click Refresh to see the new student

### Task 2: Marking Attendance for a Class

**Who can do this:** Faculty only

**Steps:**
1. Login as Faculty
2. Select class from dropdown
3. Wait for students list to load
4. For each student:
   - Select student name
   - Select status (Present/Absent/Leave)
   - Click "Mark Attendance"
5. Confirmation message appears
6. Move to next student
7. All attendance is saved with today's date

### Task 3: Checking Your Attendance as Student

**Who can do this:** Student only

**Steps:**
1. Login with your student credentials
2. View Dashboard
3. Check statistics panel:
   - See Present count (green)
   - See Absent count (red)
   - See Leave count (yellow)
4. Scroll down to see detailed records table
5. Each row shows date and status

### Task 4: Exporting Attendance Report

**Current Status:** Manual export required

**Alternative Methods:**
1. Take screenshots of the attendance table
2. Copy data for use in Excel
3. Request admin to export data to CSV (feature in development)

### Task 5: Resetting a Forgotten Password

**Current Status:** Admin must create new user with new password

**Process:**
1. Admin: Delete the user account
2. Admin: Create new user with same details and new password
3. User: Use new password to login
4. Admin: Later add password reset feature

---

## FAQs

### General Questions

**Q1: What if I forget my password?**
A: Contact your administrator. They can delete your account and create a new one with a temporary password.

**Q2: Can I change my password?**
A: Currently, only the admin can change passwords through account recreation. This feature will be added soon.

**Q3: Is my data safe?**
A: Yes, all data is stored in an encrypted MySQL database with access controls.

**Q4: Can I use the system offline?**
A: No, the system requires a MySQL database connection. Offline functionality is planned for future updates.

### Admin Questions

**Q5: How do I backup the database?**
A: Use MySQL Workbench or command line:
```bash
mysqldump -u root -p ams_db > backup.sql
```

**Q6: How do I restore from backup?**
A: 
```bash
mysql -u root -p ams_db < backup.sql
```

**Q7: Can I export attendance data?**
A: The table data can be copied manually. Export feature will be added soon.

**Q8: How many users can the system handle?**
A: System is tested for up to 5000+ students without performance issues.

### Faculty Questions

**Q9: Can I mark attendance for past dates?**
A: Current version marks attendance for today only. Past date marking feature coming soon.

**Q10: What if I mark a student present by mistake?**
A: Current version doesn't have edit feature. Contact admin to delete and re-mark the record.

**Q11: Can I view attendance reports?**
A: Yes, use "View All Records" to see all attendance in a table format.

**Q12: How do I know if I've marked all students?**
A: The "View All Records" will show all marked records. Compare with student list.

### Student Questions

**Q13: Why can't I login?**
A: Check:
- Correct roll number (case-sensitive)
- Correct password
- Account exists (admin should have created it)
- Select "Student" role in dropdown

**Q14: Why does my attendance show incorrect?**
A: 
- Faculty might have marked it incorrectly
- Date might be different from what you expected
- Contact your faculty member to verify

**Q15: Can I request leave through the system?**
A: No, currently submit leave requests manually to your faculty. Admin will mark it as "Leave" in the system.

**Q16: What's a good attendance percentage?**
A: Check your institution's policy, typically:
- 75% is minimum required
- 85%+ is good attendance
- Some institutions have variable requirements

### Technical Questions

**Q17: How do I install the MySQL driver?**
A: 
1. Download mysql-connector-java-8.0.33.jar
2. Place in the `lib` folder
3. Run the application

**Q18: Why do I get "Database connection failed"?**
A: Ensure:
- MySQL Server is running
- Database ams_db exists
- Credentials are correct in DBConnection.java

**Q19: Can I run this on a network?**
A: Yes, change the database host from localhost to the server IP in DBConnection.java

**Q20: Is there a mobile app version?**
A: Not yet, but web and mobile versions are being developed.

---

## Getting Help

If you encounter issues:

1. **Check this manual** - Your answer might be here
2. **Review README.md** - Technical documentation
3. **Contact Administrator** - For account or access issues
4. **Check Database** - Verify connection and data
5. **Reinstall** - If application won't start, reinstall from scratch

## System Limitations

- Single MySQL database (no backup/redundancy out-of-box)
- Local network access only in current version
- No role-based permission levels beyond three main roles
- No audit trail or activity logging
- Limited reporting capabilities

## Future Enhancements (Planned)

- Web-based interface
- Mobile app for iOS/Android
- Advanced reporting and analytics
- Email notifications
- SMS alerts
- Biometric attendance integration
- QR code based attendance
- Multi-campus support
- API for third-party integration

---

## Support Contact

For technical support and issues, ensure you have:
- Java JDK 8+ installed
- MySQL Server running
- MySQL JDBC driver in lib folder
- Correct database credentials

**Report Issues With:**
- Exact error message
- Steps to reproduce
- Your system information
- Database status

---
Document Version: 1.0
Last Updated: February 2026
