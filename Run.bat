:: Centralized Attendance Management System - Compile & Run Script
@echo off

echo ===================================
echo   AMS - Compile & Run Script
echo ===================================

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo Error: Java is not installed or not in PATH
    pause
    exit /b 1
)

echo.
echo Compiling Java files...
echo.

REM Navigate to src directory
cd /d "%~dp0src"

REM Compile all Java files
javac -d . ams/ui/LoginFrame.java 2>nul

if errorlevel 1 (
    echo.
    echo Warning: Compilation without MySQL driver completed
    echo Note: You need to add MySQL JDBC driver to run the application
    echo.
)

echo.
echo Attempting to run the application...
echo.

REM Try to run with MySQL connector in lib folder
if exist "..\lib\mysql-connector-java-*.jar" (
    java -cp ".;..\lib\mysql-connector-java-*.jar" ams.ui.LoginFrame
) else (
    echo Warning: MySQL JDBC Driver not found in lib folder
    echo.
    echo To run the application:
    echo 1. Download mysql-connector-java-8.0.33.jar
    echo 2. Place it in the lib folder
    echo 3. Run: java -cp ".;../lib/mysql-connector-java-8.0.33.jar" ams.ui.LoginFrame
    echo.
    pause
)

cd /d "%~dp0"
pause
