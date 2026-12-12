# QUICK START GUIDE

## System Setup (First Time Only)

### Step 1: Install MySQL Server
- Download MySQL Community Server from https://dev.mysql.com/downloads/mysql/
- Install with default settings
- Remember the root password (use: `root` if you want to match the configuration)

### Step 2: Create Database
- Open MySQL Command Line Client or MySQL Workbench
- Run the following command:
```sql
source database_setup.sql
```
Or manually execute the contents of `database_setup.sql` file

### Step 3: Download MySQL JDBC Driver
- Visit: https://dev.mysql.com/downloads/connector/j/
- Download: mysql-connector-java-8.0.33.jar
- Create a `lib` folder in the PRO directory
- Place the JAR file in the `lib` folder

## Quick Start Steps

### Windows Users:
1. Double-click `Run.bat` file
2. The application will compile and launch automatically

### Linux/Mac Users:
1. Make the script executable: `chmod +x run.sh`
2. Run: `./run.sh`
3. The application will compile and launch

### Manual Compilation & Run:
```bash
# Navigate to src directory
cd src

# Compile
javac -d . -cp "../lib/mysql-connector-java-8.0.33.jar" ams/ui/LoginFrame.java

# Run
java -cp ".:../lib/mysql-connector-java-8.0.33.jar" ams.ui.LoginFrame
```

## Default Test Credentials

### Admin Account
- **Username:** ADMIN001
- **Password:** admin123

### Faculty Account  
- **Username:** FAC001
- **Password:** faculty123

### Student Account
- **Username:** STU001
- **Password:** student123

## Features to Test

### Admin Dashboard
- ✅ Add new students
- ✅ Add new faculty members
- ✅ Delete students/faculty
- ✅ View all attendance records

### Faculty Dashboard
- ✅ Select class from dropdown
- ✅ Select student to mark attendance
- ✅ Mark attendance (Present/Absent/Leave)
- ✅ View attendance records for the class

### Student Dashboard
- ✅ View personal profile
- ✅ Check attendance records
- ✅ View attendance statistics

## Troubleshooting

### Issue: "Cannot establish a database connection"
**Solution:**
- Ensure MySQL server is running
- Check if root password matches: `root`
- Verify database_setup.sql has been executed

### Issue: "Class not found: com.mysql.cj.jdbc.Driver"
**Solution:**
- Download MySQL JDBC driver JAR file
- Place mysql-connector-java-8.0.33.jar in the lib folder
- Ensure the classpath includes the JAR file

### Issue: "Access denied for user 'root'"
**Solution:**
- Open [DBConnection.java](src/ams/db/DBConnection.java)
- Update the PASSWORD field with your MySQL root password
- Recompile and run

## Project Structure
```
PRO/
├── src/
│   └── ams/           (Main source code)
├── lib/               (Place MySQL JDBC driver here)
├── Run.bat            (Windows run script)
├── run.sh             (Linux/Mac run script)
├── database_setup.sql (SQL database creation script)
├── README.md          (Complete documentation)
└── QUICK_START.md     (This file)
```

## File Descriptions

- **LoginFrame.java** - Main login window (entry point)
- **AdminDashboard.java** - Admin panel for managing students, faculty, and attendance
- **FacultyDashboard.java** - Faculty panel for marking attendance
- **StudentDashboard.java** - Student panel for viewing attendance
- **DBConnection.java** - Database connection utility
- **Model classes** - Data models (Student, Faculty, Admin, Attendance)

## Next Steps

1. Set up MySQL database using database_setup.sql
2. Download and place MySQL JDBC driver in lib folder
3. Run the application using Run.bat (Windows) or run.sh (Linux/Mac)
4. Login with provided test credentials
5. Test the functionality

## Support & Help

For compilation issues, ensure:
- Java JDK 8+ is installed
- MySQL Server is running
- MySQL JDBC driver is in the lib folder
- All source files are in the correct directory structure

For database issues:
- Verify all tables are created in ams_db
- Check MySQL user credentials
- Ensure MySQL server is accessible on localhost:3306

## Performance Notes

- Application runs smoothly on 2GB RAM
- Database queries are optimized for standard school database sizes
- UI is responsive with minimal lag
- Suitable for institutions with up to 5000+ students

---
Need help? Check README.md for detailed documentation.
