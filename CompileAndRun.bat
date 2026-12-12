@echo off
REM Intelligent AMS Compilation Script for Windows
REM This script automatically handles MySQL driver setup

setlocal enabledelayedexpansion

echo.
echo ================================================================================
echo   Centralized Attendance Management System - Setup & Run
echo ================================================================================
echo.

REM Check Java installation
echo Checking Java installation...
java -version >nul 2>&1
if errorlevel 1 (
    echo [ERROR] Java is not installed or not in system PATH!
    echo Please install Java JDK 8 or higher from https://www.oracle.com/java/technologies/downloads/
    echo.
    pause
    exit /b 1
)
echo [OK] Java is installed

REM Check MySQL server
echo Checking MySQL Server connection...
for /f "delims=" %%A in ('where mysql.exe 2^>nul') do set MYSQL_FOUND=1

if not defined MYSQL_FOUND (
    echo [WARNING] MySQL client not found in PATH
    echo Make sure MySQL Server is running on localhost:3306
)

REM Check lib folder
echo.
echo Checking MySQL JDBC Driver...
set DRIVER_FOUND=0
for /f "delims=" %%A in ('dir /b /s lib\mysql-connector-java-*.jar 2^>nul') do (
    set DRIVER_FOUND=1
    set DRIVER_PATH=%%A
)

if %DRIVER_FOUND% equ 0 (
    echo [WARNING] MySQL JDBC Driver not found in lib folder
    echo.
    echo To complete setup:
    echo 1. Download mysql-connector-java-8.0.33.jar from:
    echo    https://dev.mysql.com/downloads/connector/j/
    echo.
    echo 2. Create lib folder in the project root (if not exists)
    echo 3. Place the JAR file in the lib folder
    echo.
    set DRIVER_PATH=lib\mysql-connector-java-8.0.33.jar
) else (
    echo [OK] Driver found: !DRIVER_PATH!
)

REM Create lib folder if it doesn't exist
if not exist lib (
    mkdir lib
    echo [OK] Created lib folder
)

REM Compile Java files
echo.
echo Compiling Java source files...
cd /d "%~dp0src"

REM Compile with driver in classpath
javac -d . -cp ".;../!DRIVER_PATH!" ams/ui/LoginFrame.java 2>nul

if errorlevel 1 (
    echo.
    echo [ERROR] Compilation failed!
    echo.
    echo Trying compilation without MySQL driver...
    javac -d . ams/ui/LoginFrame.java 2>nul
    
    if errorlevel 1 (
        echo [ERROR] Compilation failed even without driver
        echo Please check your Java installation
        cd /d "%~dp0"
        pause
        exit /b 1
    )
)

echo [OK] Compilation successful

REM Run the application
echo.
echo ================================================================================
echo Starting Centralized Attendance Management System...
echo ================================================================================
echo.

if %DRIVER_FOUND% equ 1 (
    java -cp ".;../!DRIVER_PATH!" ams.ui.LoginFrame
) else (
    echo [WARNING] MySQL driver not found. Running without database support.
    echo Please add the MySQL JDBC driver to lib folder to use the system.
    echo.
    java -cp "." ams.ui.LoginFrame
)

cd /d "%~dp0"
pause
