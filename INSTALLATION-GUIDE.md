# Installation and Setup Guide - To-Do Application

## Quick Start Guide

This guide will help you set up and run the Student To-Do Application on your local machine.

---

## Prerequisites

Before you begin, ensure you have the following installed:

1. **Java Development Kit (JDK) 17 or higher**
   - Download from: https://www.oracle.com/java/technologies/downloads/
   - Verify installation: `java -version`

2. **Apache Maven 3.6+**
   - Download from: https://maven.apache.org/download.cgi
   - Verify installation: `mvn -version`

3. **MySQL Server 8.0+**
   - Download from: https://dev.mysql.com/downloads/mysql/
   - Verify installation: `mysql --version`

4. **IDE (Optional but Recommended)**
   - IntelliJ IDEA (Recommended): https://www.jetbrains.com/idea/
   - Eclipse: https://www.eclipse.org/downloads/
   - Visual Studio Code: https://code.visualstudio.com/

5. **Postman (For API Testing)**
   - Download from: https://www.postman.com/downloads/

---

## Installation Steps

### Step 1: Database Setup

1. **Start MySQL Server**
   ```bash
   # On Windows (if MySQL is in PATH)
   net start MySQL80
   
   # On macOS/Linux
   sudo service mysql start
   # OR
   sudo systemctl start mysql
   ```

2. **Create Database** (Optional - will be created automatically)
   ```bash
   mysql -u root -p
   ```
   
   Then in MySQL:
   ```sql
   CREATE DATABASE todo_db;
   EXIT;
   ```

3. **Configure Database Credentials**
   
   Open `src/main/resources/application.properties` and update:
   ```properties
   spring.datasource.username=YOUR_MYSQL_USERNAME
   spring.datasource.password=YOUR_MYSQL_PASSWORD
   ```

### Step 2: Project Setup

1. **Extract Project Files**
   - Extract the todo-app folder to your desired location

2. **Open Terminal/Command Prompt**
   ```bash
   cd path/to/todo-app
   ```

3. **Build the Project**
   ```bash
   mvn clean install
   ```
   
   This will:
   - Download all dependencies
   - Compile the code
   - Run tests
   - Create executable JAR file

### Step 3: Run the Application

**Option 1: Using Maven**
```bash
mvn spring-boot:run
```

**Option 2: Using JAR file**
```bash
java -jar target/todo-application-1.0.0.jar
```

**Option 3: Using IDE**
- Open project in your IDE
- Navigate to `TodoApplication.java`
- Right-click and select "Run"

### Step 4: Verify Installation

1. **Check Console Output**
   
   You should see:
   ```
   Started TodoApplication in X.XXX seconds
   ```

2. **Test Health Endpoint** (Optional)
   
   Open browser and go to:
   ```
   http://localhost:8080
   ```

3. **Database Tables**
   
   Check if tables were created:
   ```bash
   mysql -u root -p
   USE todo_db;
   SHOW TABLES;
   ```
   
   You should see:
   - users
   - user_roles
   - tasks

---

## Testing the API

### Using Postman

1. **Import Postman Collection**
   - Open Postman
   - Click "Import"
   - Select `TodoApp-Postman-Collection.json`
   - Set `base_url` variable to `http://localhost:8080`

2. **Register a User**
   - Select "Register User" request
   - Click "Send"
   - You should get a 201 response with a JWT token

3. **Login**
   - Select "Login User" request
   - Click "Send"
   - Token will be automatically saved to environment variable

4. **Create a Task**
   - Select "Create Task" request
   - Click "Send"
   - You should get a 201 response with task details

5. **Get All Tasks**
   - Select "Get All Tasks" request
   - Click "Send"
   - You should see list of your tasks

### Using cURL

1. **Register User**
   ```bash
   curl -X POST http://localhost:8080/api/auth/register \
     -H "Content-Type: application/json" \
     -d '{
       "username": "teststudent",
       "email": "test@student.com",
       "password": "test123"
     }'
   ```

2. **Login** (Save the token from response)
   ```bash
   curl -X POST http://localhost:8080/api/auth/login \
     -H "Content-Type: application/json" \
     -d '{
       "username": "teststudent",
       "password": "test123"
     }'
   ```

3. **Create Task** (Replace YOUR_TOKEN)
   ```bash
   curl -X POST http://localhost:8080/api/tasks \
     -H "Content-Type: application/json" \
     -H "Authorization: Bearer YOUR_TOKEN" \
     -d '{
       "title": "Complete Assignment",
       "description": "Finish Spring Boot project",
       "dueDate": "2024-12-31T23:59:59",
       "priority": "HIGH",
       "category": "Academic",
       "status": "PENDING"
     }'
   ```

---

## Common Issues and Solutions

### Issue 1: Port 8080 Already in Use

**Solution:**
Change the port in `application.properties`:
```properties
server.port=8081
```

### Issue 2: Database Connection Failed

**Possible Causes:**
- MySQL server not running
- Wrong username/password
- Database doesn't exist

**Solutions:**
1. Start MySQL:
   ```bash
   # Windows
   net start MySQL80
   
   # macOS/Linux
   sudo service mysql start
   ```

2. Check credentials in `application.properties`

3. Ensure database exists:
   ```sql
   CREATE DATABASE IF NOT EXISTS todo_db;
   ```

### Issue 3: Maven Build Failed

**Solution:**
1. Clear Maven cache:
   ```bash
   mvn clean
   ```

2. Delete `.m2/repository` folder and rebuild

3. Check internet connection (Maven downloads dependencies)

### Issue 4: JWT Token Invalid

**Possible Causes:**
- Token expired (24 hours default)
- Token not included in header
- Wrong format

**Solution:**
1. Login again to get new token

2. Ensure header format:
   ```
   Authorization: Bearer YOUR_TOKEN_HERE
   ```

### Issue 5: Cannot Create Tables

**Solution:**
Check Hibernate configuration in `application.properties`:
```properties
spring.jpa.hibernate.ddl-auto=update
```

Or manually create tables using `database-init.sql`

---

## Default Credentials for Testing

After running the application, you can use these test accounts:

**Regular Member:**
- Username: `member1`
- Password: `member123`
- Role: MEMBER

**Admin:**
- Username: `admin`
- Password: `admin123`
- Role: ADMIN

**Note:** These are created only if you run the `database-init.sql` script manually.

---

## Development Mode

For development, you can enable auto-reload:

1. **Using Spring Boot DevTools** (already included)
   - Code changes will trigger automatic restart

2. **Hot Swap** (in IDE)
   - IntelliJ IDEA: Enable "Build project automatically"
   - Eclipse: Enable "Project > Build Automatically"

---

## Production Deployment

### Creating Production JAR

```bash
mvn clean package -DskipTests
```

The JAR file will be in `target/` directory.

### Running in Production

```bash
java -jar target/todo-application-1.0.0.jar \
  --spring.profiles.active=prod \
  --server.port=8080
```

### Environment Variables

Set these for production:
```bash
export SPRING_DATASOURCE_URL=jdbc:mysql://production-server:3306/todo_db
export SPRING_DATASOURCE_USERNAME=prod_user
export SPRING_DATASOURCE_PASSWORD=secure_password
export JWT_SECRET=your-production-secret-key
```

---

## Next Steps

1. **Read the API Documentation** - See `README.md`
2. **Explore the Code** - Understand the architecture
3. **Run Tests** - `mvn test`
4. **Customize** - Add your own features
5. **Deploy** - Deploy to cloud (Heroku, AWS, Azure)

---

## Getting Help

If you encounter issues:

1. Check console logs for error messages
2. Review the troubleshooting section
3. Check MySQL error logs
4. Verify all prerequisites are installed correctly

---

## Project Structure Overview

```
todo-app/
├── src/
│   ├── main/
│   │   ├── java/com/todoapp/
│   │   │   ├── controller/      # REST Controllers
│   │   │   ├── model/           # Entity Classes
│   │   │   ├── repository/      # Data Access
│   │   │   ├── service/         # Business Logic
│   │   │   ├── security/        # Security Config
│   │   │   ├── config/          # App Config
│   │   │   └── dto/             # Data Transfer Objects
│   │   └── resources/
│   │       └── application.properties
│   └── test/                    # Unit Tests
├── pom.xml                      # Maven Configuration
├── README.md                    # Main Documentation
└── database-init.sql            # Database Script
```

---

## Additional Resources

- **Spring Boot Documentation**: https://spring.io/projects/spring-boot
- **Spring Security**: https://spring.io/projects/spring-security
- **JWT Tutorial**: https://jwt.io/introduction
- **MySQL Documentation**: https://dev.mysql.com/doc/

---

**Success!** You now have the To-Do Application running on your machine. 🎉

For any questions or issues, refer to the README.md or project documentation.
