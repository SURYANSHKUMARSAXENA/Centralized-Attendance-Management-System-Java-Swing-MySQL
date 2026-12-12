# MySQL JDBC Driver Download Instructions

## Download MySQL JDBC Driver

The application requires MySQL Connector/J to communicate with the MySQL database.

### Option 1: Download from Official Source
1. Go to: https://dev.mysql.com/downloads/connector/j/
2. Download mysql-connector-java-8.0.33.jar (or latest 8.x version)
3. Accept the license agreement

### Option 2: Using Maven (if you have Maven installed)
```xml
<dependency>
    <groupId>mysql</groupId>
    <artifactId>mysql-connector-java</artifactId>
    <version>8.0.33</version>
</dependency>
```

### Installation Steps
1. Create a `lib` folder in the project root directory if it doesn't exist
2. Download mysql-connector-java-8.0.33.jar
3. Place the JAR file in the `lib` folder
4. Run the application using the provided Run.bat (Windows) or run.sh (Linux/Mac)

### Alternative: Download Links
- Official MySQL: https://dev.mysql.com/downloads/connector/j/
- Maven Central: https://mvnrepository.com/artifact/mysql/mysql-connector-java/8.0.33

### Verify Installation
After placing the JAR file in the lib folder, you should see:
```
PRO/
├── lib/
│   └── mysql-connector-java-8.0.33.jar
```

## Troubleshooting

If you get "com.mysql.cj.jdbc.Driver not found" error:
1. Ensure the JAR file is in the lib folder
2. Check that you're running the application with the correct classpath
3. Verify the exact version number of your JAR file

## Database Configuration

Before running the application, ensure:
1. MySQL Server is running
2. Database 'ams_db' is created (run database_setup.sql)
3. Credentials are correct (User: root, Password: root)

See README.md for complete setup instructions.
