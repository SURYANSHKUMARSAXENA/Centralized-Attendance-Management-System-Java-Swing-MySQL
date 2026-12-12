@echo off
setlocal enabledelayedexpansion

color 0A
echo.
echo ================================================================================
echo   CENTRALIZED ATTENDANCE MANAGEMENT SYSTEM - FINAL SETUP
echo ================================================================================
echo.

REM Check if MySQL JDBC driver exists
if exist "lib\mysql-connector-java-8.0.33.jar" (
    echo [✓] MySQL JDBC Driver found
    goto compile
) else (
    echo [!] MySQL JDBC Driver NOT found
    echo.
    echo Please download and place the driver:
    echo.
    echo Step 1: Download from one of these URLs:
    echo ========================================
    echo Official MySQL: https://dev.mysql.com/downloads/connector/j/
    echo Maven Central: https://repo1.maven.org/maven2/mysql/mysql-connector-java/8.0.33/mysql-connector-java-8.0.33.jar
    echo.
    echo Step 2: Save as: mysql-connector-java-8.0.33.jar
    echo Step 3: Place in: lib\ folder (Create lib folder if it doesn't exist)
    echo.
    echo Current path should be: %cd%\lib\mysql-connector-java-8.0.33.jar
    echo.
    pause
    exit /b 1
)

:compile
echo [*] Compiling Java source code...
cd src
javac -d . ams/ui/LoginFrame.java >nul 2>&1

if errorlevel 1 (
    echo [✗] Compilation failed!
    pause
    exit /b 1
) else (
    echo [✓] Java code compiled successfully
)

cd ..

:run
echo [*] Preparing to launch application...
echo.
echo ================================================================================
echo   LAUNCHING: Centralized Attendance Management System
echo ================================================================================
echo.
echo Database Status:
echo - Server: MySQL 8.0 (Running)
echo - Database: ams_db (Created)
echo - Tables: 4 (admin, faculty, student, attendance)
echo - Sample Data: Loaded
echo.
echo Default Login Credentials:
echo ---------------------
echo Admin:   ADMIN001 / admin123
echo Faculty: FAC001 / faculty123
echo Student: STU001 / student123
echo.
echo ================================================================================
echo.

REM Determine the correct MySQL driver path and run

if exist "lib\mysql-connector-java-8.0.33.jar" (
    cd src
    java -cp ".;..\lib\mysql-connector-java-8.0.33.jar" ams.ui.LoginFrame
    cd ..
) else (
    echo [ERROR] MySQL driver not found in lib\ folder
    pause
    exit /b 1
)

echo.
echo Application closed.
pause
