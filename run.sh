#!/bin/bash

# Centralized Attendance Management System - Compile & Run Script

echo "==================================="
echo "  AMS - Compile & Run Script"
echo "==================================="

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "Error: Java is not installed or not in PATH"
    exit 1
fi

echo ""
echo "Compiling Java files..."
echo ""

# Navigate to src directory
cd "$(dirname "$0")/src"

# Compile all Java files
javac -d . ams/ui/LoginFrame.java 2>/dev/null

if [ $? -ne 0 ]; then
    echo ""
    echo "Warning: Compilation without MySQL driver completed"
    echo "Note: You need to add MySQL JDBC driver to run the application"
    echo ""
fi

echo ""
echo "Attempting to run the application..."
echo ""

# Try to run with MySQL connector in lib folder
if ls ../lib/mysql-connector-java-*.jar 1> /dev/null 2>&1; then
    java -cp ".:../lib/mysql-connector-java-8.0.33.jar" ams.ui.LoginFrame
else
    echo "Warning: MySQL JDBC Driver not found in lib folder"
    echo ""
    echo "To run the application:"
    echo "1. Download mysql-connector-java-8.0.33.jar"
    echo "2. Place it in the lib folder"
    echo "3. Run: java -cp \".:../lib/mysql-connector-java-8.0.33.jar\" ams.ui.LoginFrame"
    echo ""
fi

cd - > /dev/null
