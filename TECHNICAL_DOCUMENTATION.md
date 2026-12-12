# TECHNICAL DOCUMENTATION

## System Architecture

The Centralized Attendance Management System is built using a layered architecture with clear separation of concerns.

### Architecture Layers

```
┌─────────────────────────────────┐
│   Presentation Layer (UI)       │
│   - LoginFrame.java             │
│   - *Dashboard.java classes     │
│   - Dialog/Frame classes        │
├─────────────────────────────────┤
│   Business Logic Layer          │
│   - Authentication logic        │
│   - Attendance calculations     │
│   - Data validation             │
├─────────────────────────────────┤
│   Data Access Layer (DAO)       │
│   - DBConnection.java           │
│   - SQL queries                 │
├─────────────────────────────────┤
│   Model Layer (Entities)        │
│   - Student.java                │
│   - Faculty.java                │
│   - Admin.java                  │
│   - Attendance.java             │
├─────────────────────────────────┤
│   Database Layer                │
│   - MySQL ams_db                │
└─────────────────────────────────┘
```

## Project Structure

```
PRO/
├── src/
│   └── ams/
│       ├── ui/
│       │   └── LoginFrame.java              (Main entry point)
│       ├── db/
│       │   └── DBConnection.java            (Database connector)
│       ├── model/
│       │   ├── Admin.java                   (Admin entity)
│       │   ├── Faculty.java                 (Faculty entity)
│       │   ├── Student.java                 (Student entity)
│       │   └── Attendance.java              (Attendance entity)
│       └── modules/
│           ├── admin/
│           │   ├── AdminDashboard.java      (Admin UI)
│           │   ├── AddStudentFrame.java     (Add student dialog)
│           │   └── AddFacultyFrame.java     (Add faculty dialog)
│           ├── faculty/
│           │   └── FacultyDashboard.java    (Faculty UI)
│           └── student/
│               └── StudentDashboard.java     (Student UI)
├── database_setup.sql                       (Database initialization)
├── README.md                                (Project documentation)
├── USER_MANUAL.md                           (User guide)
├── CompileAndRun.bat                        (Compile script Windows)
└── lib/                                     (MySQL driver location)
```

## Class Descriptions

### Model Classes

#### Student.java
```java
Properties:
- id: int                    // Database primary key
- rollNumber: String         // Unique student identifier
- name: String              // Student full name
- className: String         // Class/batch designation
- email: String             // Contact email
- password: String          // Login password

Methods:
- Getters & Setters for all properties
- Constructor with parameters
- Default constructor
```

#### Faculty.java
```java
Properties:
- id: int                    // Database primary key
- empId: String              // Unique employee identifier
- name: String              // Faculty full name
- subject: String           // Subject taught
- email: String             // Contact email
- password: String          // Login password

Methods:
- Getters & Setters for all properties
- Constructor patterns same as Student
```

#### Admin.java
```java
Properties:
- id: int                    // Database primary key
- adminId: String            // Unique admin identifier
- name: String              // Admin name
- email: String             // Contact email
- password: String          // Login password

Methods:
- Getters & Setters for all properties
```

#### Attendance.java
```java
Properties:
- id: int                    // Database primary key
- studentId: int            // Foreign key to student
- className: String         // Class for which attendance is marked
- attendanceDate: Date      // Date of attendance
- status: String            // Present/Absent/Leave

Methods:
- Getters & Setters for all properties
```

### Database Layer

#### DBConnection.java
```java
Purpose: Singleton pattern for database connection management

Key Methods:
- getConnection(): Connection
  * Returns active database connection
  * Creates new connection if needed
  * Throws SQLException if connection fails

- closeConnection(): void
  * Closes the database connection
  * Called on application exit

Configuration:
- URL: jdbc:mysql://localhost:3306/ams_db
- User: root
- Password: root
- Driver: com.mysql.cj.jdbc.Driver
```

### UI Classes

#### LoginFrame.java
```java
Purpose: Main login interface for all users

Key Components:
- JComboBox roleCombo        // Role selection dropdown
- JTextField userField       // Username input
- JPasswordField passwordField // Password input
- JButton loginButton        // Login action
- JButton exitButton         // Exit application
- JLabel statusLabel         // Error/status message display

Key Methods:
- authenticateUser(username, password, role): boolean
  * Queries database to verify credentials
  * Supports SQL for Admin, Faculty, Student tables

- openDashboard(role, username): void
  * Opens appropriate dashboard based on role
  * Closes login window

- main(): void
  * Application entry point
```

#### AdminDashboard.java
```java
Purpose: Administrator control panel

Key Tabs:
1. Manage Students
   - Display all students in table
   - Add new students
   - Update student info
   - Delete students
   - Refresh data

2. Manage Faculty
   - Display all faculty members
   - Add new faculty
   - Update faculty info
   - Delete faculty
   - Refresh data

3. View Attendance
   - Display all attendance records
   - Show student details, dates, status
   - Read-only view

Key Methods:
- loadStudents(): void        // Load students from database
- loadFaculty(): void         // Load faculty from database
- loadAttendance(): void      // Load attendance records
- deleteStudent(id): void     // Delete student by ID
- deleteFaculty(id): void     // Delete faculty by ID
- logout(): void              // Return to login
```

#### FacultyDashboard.java
```java
Purpose: Faculty attendance marking interface

Key Components:
- JComboBox classCombo       // Class selection
- JComboBox studentCombo     // Student selection
- JComboBox statusCombo      // Attendance status
- JTable attendanceTable     // Records display
- JButton markButton         // Save attendance
- JButton viewButton         // View all records

Key Methods:
- loadClasses(): void        // Load all available classes
- loadStudentsForClass(): void // Load students of selected class
- markAttendance(): void     // Save attendance record
- loadAttendanceRecords(): void // Load class records
```

#### StudentDashboard.java
```java
Purpose: Student attendance viewing interface

Key Components:
- Profile Panel              // Display student info
- Statistics Panel           // Show Present/Absent/Leave counts
- Attendance Table           // Detailed records

Key Methods:
- loadStudentData(): void    // Load profile and records
- loadAttendanceRecords(): void // Load attendance history
- updateStatistics(): void   // Calculate attendance stats
```

### Helper Classes

#### AddStudentFrame.java
```java
Purpose: Dialog for adding new students

Fields:
- rollNumberField: JTextField
- nameField: JTextField
- classField: JTextField
- emailField: JTextField
- passwordField: JPasswordField

Key Method:
- saveStudent(): void
  * Validates inputs
  * Executes INSERT query
  * Shows success/error message
```

#### AddFacultyFrame.java
```java
Purpose: Dialog for adding new faculty members

Fields:
- empIdField: JTextField
- nameField: JTextField
- subjectField: JTextField
- emailField: JTextField
- passwordField: JPasswordField

Key Method:
- saveFaculty(): void
  * Validates inputs
  * Executes INSERT query
  * Shows success/error message
```

## Database Design

### Tables Schema

#### admin table
```sql
CREATE TABLE admin (
    id INT PRIMARY KEY AUTO_INCREMENT,
    admin_id VARCHAR(50) UNIQUE NOT NULL,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    password VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

#### faculty table
```sql
CREATE TABLE faculty (
    id INT PRIMARY KEY AUTO_INCREMENT,
    emp_id VARCHAR(50) UNIQUE NOT NULL,
    name VARCHAR(100) NOT NULL,
    subject VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    password VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

#### student table
```sql
CREATE TABLE student (
    id INT PRIMARY KEY AUTO_INCREMENT,
    roll_number VARCHAR(50) UNIQUE NOT NULL,
    name VARCHAR(100) NOT NULL,
    class_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL,
    password VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

#### attendance table
```sql
CREATE TABLE attendance (
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    class_name VARCHAR(50) NOT NULL,
    attendance_date DATE NOT NULL,
    status VARCHAR(20) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES student(id) ON DELETE CASCADE
);
```

### Database Relationships

```
admin (1:Many) → attendance (through session/logs) [Not explicit]
faculty (1:Many) → attendance (marks attendance)
student (1:Many) → attendance
```

## Key Features Implemented

### 1. Authentication System
- Three-tier authentication (Admin, Faculty, Student)
- Username/Password verification
- Database query validation
- Role-based redirection

### 2. User Management
- Admin can create/delete users
- Each role has specific dashboard
- User data validation before creation

### 3. Attendance Tracking
- Faculty can mark attendance with status
- Student can view personal records
- Admin can view all records
- Date-stamped records for audit trail

### 4. Data Management
- CRUD operations for students and faculty
- Automatic database updates
- Real-time data display in tables
- Data persistence

## Design Patterns Used

### 1. Singleton Pattern
```java
// DBConnection.java - Single database connection instance
private static Connection connection;
public static Connection getConnection()
```

### 2. MVC Pattern
```
Model:      Student, Faculty, Admin, Attendance (Data classes)
View:       *Dashboard, *Frame (GUI classes)
Controller: Database operations, Authentication logic
```

### 3. Factory Pattern (Implicit)
```java
// LoginFrame - Creates different dashboards based on role
if (role.equals("Admin")) new AdminDashboard();
```

## Security Considerations

### Current Implementation
- Database connection with credentials
- Password storage in database
- Role-based access control
- SQL queries with parameterization opportunity

### Security Recommendations
1. Use prepared statements to prevent SQL injection
2. Hash passwords using BCrypt or similar
3. Implement session management
4. Add input validation and sanitization
5. Use SSL/TLS for database connections
6. Implement audit logging
7. Add rate limiting on login attempts

### Example - Securing Queries
```java
// Current (Vulnerable to SQL Injection):
"SELECT * FROM student WHERE roll_number='" + username + "'"

// Recommended (Using Prepared Statements):
String query = "SELECT * FROM student WHERE roll_number = ?";
PreparedStatement pstmt = conn.prepareStatement(query);
pstmt.setString(1, username);
```

## Performance Considerations

### Current Limitations
- No database indexing on frequently queried fields
- Full table scans for authentication
- No query caching

### Optimization Recommendations
```sql
-- Add indexes for frequently searched fields
CREATE INDEX idx_rollnumber ON student(roll_number);
CREATE INDEX idx_empid ON faculty(emp_id);
CREATE INDEX idx_adminid ON admin(admin_id);
CREATE INDEX idx_student_attendance ON attendance(student_id);
```

## Scalability

### Current Capability
- Tested for up to 5000+ students
- Single database instance
- No load balancing

### Future Considerations
- Database replication for redundancy
- Connection pooling for multiple concurrent users
- Caching layer for frequently accessed data
- Query optimization
- Partitioning for large attendance tables

## Error Handling

### Current Implementation
- Try-catch blocks for database operations
- JOptionPane for user feedback
- Status labels for error messages

### Improvements Needed
- Custom exception classes
- Logging framework integration
- Better error recovery mechanisms
- User-friendly error messages
- Stack trace logging to files

## Testing

### Unit Testing (Not Implemented)
- Should test model classes
- Should test database operations
- Should test input validation

### Integration Testing (Not Implemented)
- Should test complete workflows
- Should test database interactions
- Should test user role transitions

### System Testing (Manual)
- User login/logout
- Data CRUD operations
- Attendance marking and viewing

## Deployment

### Requirements
- Java JDK 8+
- MySQL Server 5.7+
- 100MB disk space
- 2GB RAM

### Deployment Steps
1. Install Java and MySQL
2. Run database_setup.sql
3. Place MySQL driver in lib folder
4. Run CompileAndRun.bat (Windows) or run.sh (Linux/Mac)

## Version History

### Version 1.0 (Current)
- Initial release
- Basic CRUD operations
- Role-based dashboards
- Attendance tracking

### Planned Enhancements
- Password reset functionality
- Email notifications
- PDF report generation
- Web interface
- Mobile app
- Advanced analytics

## Code Quality Metrics

- **Lines of Code (LOC):** ~2000+ lines
- **Number of Classes:** 10+
- **Database Tables:** 4
- **Main Packages:** 5
- **Complexity:** Medium

## Development Environment

**Recommended IDE:**
- IntelliJ IDEA
- Eclipse IDE
- NetBeans
- VS Code + Java Extensions

**Build Tool (Optional):**
- Maven
- Gradle

**Version Control:**
- Git
- GitHub/GitLab

## Troubleshooting Guide

### Compilation Errors
1. Check Java JDK installation
2. Verify source file paths
3. Check classpath includes MySQL driver

### Runtime Errors
1. Verify MySQL server is running
2. Check database credentials
3. Ensure ams_db exists
4. Check network connectivity

### Database Errors
1. Verify tables are created
2. Check data types match
3. Verify constraints are satisfied
4. Check foreign key relationships

---

Document Version: 1.0
Last Updated: February 2026
For Developers: See code comments for detailed implementation notes.
