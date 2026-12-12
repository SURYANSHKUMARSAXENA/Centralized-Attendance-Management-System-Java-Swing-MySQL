# CONFIGURATION GUIDE

## Table of Contents
1. [Database Configuration](#database-configuration)
2. [Application Configuration](#application-configuration)
3. [System Configuration](#system-configuration)
4. [Advanced Configuration](#advanced-configuration)

## Database Configuration

### Default Configuration
```
Host:     localhost
Port:     3306
Database: ams_db
User:     root
Password: root
Driver:   MySQL Connector/J 8.0.33
```

### Changing Database Host

**Step 1:** Locate DBConnection.java
```
File Path: src/ams/db/DBConnection.java
```

**Step 2:** Modify the connection string
```java
// BEFORE (Line 6):
private static final String URL = "jdbc:mysql://localhost:3306/ams_db";

// AFTER (for remote server):
private static final String URL = "jdbc:mysql://192.168.1.100:3306/ams_db";
// OR
private static final String URL = "jdbc:mysql://db.example.com:3306/ams_db";
```

**Step 3:** Recompile and run
```bash
cd src
javac -d . -cp "../lib/mysql-connector-java-8.0.33.jar" ams/ui/LoginFrame.java
java -cp ".:../lib/mysql-connector-java-8.0.33.jar" ams.ui.LoginFrame
```

### Changing Database Port

```java
// If MySQL is running on port 3307 instead of 3306:
private static final String URL = "jdbc:mysql://localhost:3307/ams_db";
```

### Changing Database Credentials

**Step 1:** Open `src/ams/db/DBConnection.java`

**Step 2:** Modify these lines (lines 7-8):
```java
// BEFORE:
private static final String USER = "root";
private static final String PASSWORD = "root";

// AFTER (if using different credentials):
private static final String USER = "newuser";
private static final String PASSWORD = "newpassword";
```

**Step 3:** Create the user in MySQL (if needed):
```sql
-- Connect to MySQL
mysql -u root -p

-- Create new user
CREATE USER 'newuser'@'localhost' IDENTIFIED BY 'newpassword';

-- Grant privileges
GRANT ALL PRIVILEGES ON ams_db.* TO 'newuser'@'localhost';
FLUSH PRIVILEGES;

-- Verify
SHOW GRANTS FOR 'newuser'@'localhost';
```

### Using Different Database Name

```java
// To use a database named 'attendance_system' instead of 'ams_db':
private static final String URL = "jdbc:mysql://localhost:3306/attendance_system";
```

Then run database setup with the new database name:
```bash
CREATE DATABASE attendance_system;
mysql -u root -p attendance_system < database_setup.sql
```

## Application Configuration

### Changing Login Credentials

### Adding New Admin User

```sql
-- Connect to MySQL
mysql -u root -p ams_db

-- Insert new admin
INSERT INTO admin (admin_id, name, email, password) 
VALUES ('ADMIN002', 'New Admin', 'newadmin@ams.com', 'newpassword');

-- Exit MySQL
EXIT;
```

### Adding Faculty Members

```sql
INSERT INTO faculty (emp_id, name, subject, email, password) 
VALUES ('FAC004', 'Dr. Smith', 'History', 'smith@ams.com', 'faculty123');
```

### Adding Students

```sql
INSERT INTO student (roll_number, name, class_name, email, password) 
VALUES ('STU010', 'Rajesh Kumar', 'Class 10-A', 'rajesh@ams.com', 'student123');
```

### Bulk Insert Users from CSV

```sql
-- Load many users at once
LOAD DATA LOCAL INFILE '/path/to/students.csv' 
INTO TABLE student 
FIELDS TERMINATED BY ',' 
(roll_number, name, class_name, email, password);
```

## System Configuration

### Changing Application Window Size

**File:** Change in respective Dashboard classes

**Example - AdminDashboard.java (Line 30):**
```java
// BEFORE:
setSize(1000, 600);

// AFTER (to make window larger):
setSize(1200, 700);
```

**Other Dashboards:**
- FacultyDashboard.java - Line 30
- StudentDashboard.java - Line 31

### Changing UI Colors

**File:** Any Dashboard or LoginFrame file

**Example - LoginFrame.java:**
```java
// Change top panel color (Line 92):
topPanel.setBackground(new Color(52, 152, 219));  // Original blue

// Change to different color:
topPanel.setBackground(new Color(46, 125, 50));   // Green
topPanel.setBackground(new Color(244, 67, 54));   // Red
topPanel.setBackground(new Color(255, 152, 0));   // Orange
```

**RGB Color Reference:**
```java
new Color(52, 152, 219)   // Blue
new Color(46, 125, 50)    // Green
new Color(244, 67, 54)    // Red
new Color(255, 193, 7)    // Yellow
new Color(233, 30, 99)    // Pink
new Color(103, 58, 183)   // Purple
new Color(0, 150, 136)    // Teal
```

### Changing Font Sizes

**Example - LoginFrame.java (Line 86):**
```java
// BEFORE:
titleLabel.setFont(new Font("Arial", Font.BOLD, 18));

// AFTER (make larger):
titleLabel.setFont(new Font("Arial", Font.BOLD, 24));

// AFTER (make smaller):
titleLabel.setFont(new Font("Arial", Font.BOLD, 12));
```

### Changing Attendance Status Options

**File:** FacultyDashboard.java (Line 94)

```java
// BEFORE:
statusCombo = new JComboBox<>(new String[]{"Present", "Absent", "Leave"});

// AFTER (if you want different options):
statusCombo = new JComboBox<>(new String[]{"Present", "Absent", "Sick Leave", "Casual Leave"});
```

**Note:** Also need to update the database and SQL queries to match.

## Advanced Configuration

### Enable SQL Query Logging

**File:** Add debugging to DBConnection.java

```java
public static Connection getConnection() throws SQLException {
    try {
        if (connection == null || connection.isClosed()) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database connected successfully!");
        }
    } catch (ClassNotFoundException e) {
        e.printStackTrace();
        System.out.println("MySQL Driver not found!");
        throw new SQLException("MySQL Driver not found.");
    }
    return connection;
}
```

## Enable Debug Logging

Add to any class where you want to track operations:
```java
System.out.println("DEBUG: Attempted login with username: " + username);
System.out.println("DEBUG: Query executed: " + query);
System.out.println("DEBUG: Results found: " + resultSet.next());
```

### Connection Pool Configuration (Future Enhancement)

For better performance with multiple users:

```java
// Example using HikariCP (requires additional JAR)
HikariConfig config = new HikariConfig();
config.setJdbcUrl("jdbc:mysql://localhost:3306/ams_db");
config.setUsername("root");
config.setPassword("root");
config.setMaximumPoolSize(10);
HikariDataSource dataSource = new HikariDataSource(config);
```

### Enabling SSL for Database Connection

```java
// In DBConnection.java
private static final String URL = "jdbc:mysql://localhost:3306/ams_db?useSSL=true&requireSSL=true";
```

### Setting Table Engine

```sql
-- Change table engine to InnoDB for better consistency
ALTER TABLE student ENGINE=InnoDB;
ALTER TABLE faculty ENGINE=InnoDB;
ALTER TABLE admin ENGINE=InnoDB;
ALTER TABLE attendance ENGINE=InnoDB;
```

### Creating Database Backups Automatically

**Batch Script for Windows (backup.bat):**
```batch
@echo off
REM Automatic database backup
set BACKUP_DIR=backups
if not exist %BACKUP_DIR% mkdir %BACKUP_DIR%

REM Create timestamped backup
for /f "tokens=2-4 delims=/ " %%a in ('date /t') do (set mydate=%%c%%a%%b)
for /f "tokens=1-2 delims=/:" %%a in ('time /t') do (set mytime=%%a%%b)

mysqldump -u root -proot ams_db > %BACKUP_DIR%\backup_%mydate%_%mytime%.sql

echo Backup created: %BACKUP_DIR%\backup_%mydate%_%mytime%.sql
pause
```

### Creating Scheduled Backups (Windows Task Scheduler)

1. Open Task Scheduler
2. Create New Task
3. Set Trigger: Daily at specific time
4. Set Action: Run backup.bat
5. Enable: "Run whether user is logged in or not"

### Database Optimization

```sql
-- Optimize tables for better performance
OPTIMIZE TABLE student;
OPTIMIZE TABLE faculty;
OPTIMIZE TABLE admin;
OPTIMIZE TABLE attendance;

-- Analyze tables for query optimization
ANALYZE TABLE student;
ANALYZE TABLE faculty;
ANALYZE TABLE admin;
ANALYZE TABLE attendance;

-- Check table integrity
CHECK TABLE student;
CHECK TABLE faculty;
CHECK TABLE admin;
CHECK TABLE attendance;
```

## Configuration File (Optional)

Create a `config.properties` file for easier configuration:

**File:** `config.properties`
```properties
# Database Configuration
db.url=jdbc:mysql://localhost:3306/ams_db
db.user=root
db.password=root
db.driver=com.mysql.cj.jdbc.Driver

# Application Configuration
app.window.width=1000
app.window.height=600
app.title=Attendance Management System

# UI Configuration
ui.font.name=Arial
ui.font.size=12
ui.color.primary=0x3498DB
ui.color.secondary=0x2ECC71
```

**Then in DBConnection.java:**
```java
import java.io.InputStream;
import java.util.Properties;

public class DBConnection {
    private static Properties properties = new Properties();
    
    static {
        try {
            InputStream input = DBConnection.class.getClassLoader()
                .getResourceAsStream("config.properties");
            properties.load(input);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private static final String URL = properties.getProperty("db.url");
    private static final String USER = properties.getProperty("db.user");
    private static final String PASSWORD = properties.getProperty("db.password");
    // ... rest of the code
}
```

## Environment Variables (Advanced)

Set MySQL credentials via environment variables:

**Windows Command Prompt:**
```batch
setx DB_USER "root"
setx DB_PASSWORD "root"
setx DB_HOST "localhost"
```

**Linux/Mac Terminal:**
```bash
export DB_USER="root"
export DB_PASSWORD="root"
export DB_HOST="localhost"
```

**Then in Java:**
```java
private static final String USER = System.getenv("DB_USER");
private static final String PASSWORD = System.getenv("DB_PASSWORD");
private static final String HOST = System.getenv("DB_HOST");
private static final String URL = "jdbc:mysql://" + HOST + ":3306/ams_db";
```

## Troubleshooting Configuration

### Issue: Changes not taking effect

**Solution:**
```bash
# Always recompile after making changes
cd src
javac -d . -cp "../lib/mysql-connector-java-8.0.33.jar" ams/ui/LoginFrame.java
```

### Issue: Connection refused

**Check Configuration:**
```bash
# Verify database host is reachable
ping localhost

# Or for remote:
ping db.example.com

# Check if MySQL port is open
netstat -an | grep 3306
```

### Issue: Database not found error

**Verify Configuration:**
```sql
-- Check if database exists
mysql -u root -p -e "SHOW DATABASES;"

-- Check if user has permissions
mysql -u root -p -e "SHOW GRANTS FOR 'root'@'localhost';"
```

---

**Version:** 1.0  
**Last Updated:** February 2026  
**Note:** Always backup your database before making configuration changes.
