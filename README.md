# Student To-Do Application

## Overview
A comprehensive enterprise-level To-Do application built with Spring Boot and MySQL, designed specifically for college students to manage their academic and personal tasks effectively.

## Features

### User Management
- **User Registration & Authentication**: Secure credential-based registration and login
- **Role-Based Access Control (RBAC)**: Admin and Member roles with specific permissions
- **JWT Token Authentication**: Stateless authentication using JSON Web Tokens

### Task Management
- **CRUD Operations**: Create, Read, Update, and Delete tasks
- **Task Details**: 
  - Title and Description
  - Due Date
  - Priority Level (LOW, MEDIUM, HIGH, URGENT)
  - Category (Academic, Personal, Work, etc.)
  - Status (PENDING, IN_PROGRESS, COMPLETED)

### Search & Filtering
- Search tasks by keyword (title or description)
- Filter by category
- Filter by status
- Filter by date range
- View overdue tasks
- View upcoming tasks

### Task Completion
- Mark tasks as completed or incomplete
- Visual distinction between completed and pending tasks
- Automatic timestamp tracking for completion

### Notifications
- Get reminders for upcoming tasks (within specified hours)
- Identify overdue tasks

## Technology Stack

- **Backend Framework**: Spring Boot 3.2.0
- **Database**: MySQL
- **Security**: Spring Security with JWT
- **ORM**: JPA/Hibernate
- **Build Tool**: Maven
- **Java Version**: 17

## Project Structure

```
todo-app/
├── src/
│   ├── main/
│   │   ├── java/com/todoapp/
│   │   │   ├── controller/          # REST Controllers
│   │   │   │   ├── AuthController.java
│   │   │   │   ├── TaskController.java
│   │   │   │   └── AdminController.java
│   │   │   ├── model/               # Entity Classes
│   │   │   │   ├── User.java
│   │   │   │   ├── Task.java
│   │   │   │   ├── Role.java
│   │   │   │   ├── Priority.java
│   │   │   │   └── TaskStatus.java
│   │   │   ├── repository/          # Data Access Layer
│   │   │   │   ├── UserRepository.java
│   │   │   │   └── TaskRepository.java
│   │   │   ├── service/             # Business Logic Layer
│   │   │   │   ├── AuthService.java
│   │   │   │   ├── TaskService.java
│   │   │   │   └── CustomUserDetailsService.java
│   │   │   ├── security/            # Security Configuration
│   │   │   │   ├── JwtUtil.java
│   │   │   │   ├── JwtAuthenticationFilter.java
│   │   │   │   └── JwtAuthenticationEntryPoint.java
│   │   │   ├── config/              # Application Configuration
│   │   │   │   └── SecurityConfig.java
│   │   │   ├── dto/                 # Data Transfer Objects
│   │   │   │   ├── LoginRequest.java
│   │   │   │   ├── RegisterRequest.java
│   │   │   │   ├── AuthResponse.java
│   │   │   │   ├── TaskRequest.java
│   │   │   │   └── TaskResponse.java
│   │   │   └── TodoApplication.java # Main Application Class
│   │   └── resources/
│   │       └── application.properties
│   └── test/                        # Unit Tests
├── pom.xml
├── database-init.sql
└── README.md
```

## Installation & Setup

### Prerequisites
- JDK 17 or higher
- Maven 3.6+
- MySQL 8.0+
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

### Database Setup

1. **Install MySQL** and start the MySQL server

2. **Create Database** (optional - will be created automatically):
   ```sql
   CREATE DATABASE todo_db;
   ```

3. **Configure Database Connection**:
   Edit `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/todo_db?createDatabaseIfNotExist=true
   spring.datasource.username=YOUR_MYSQL_USERNAME
   spring.datasource.password=YOUR_MYSQL_PASSWORD
   ```

### Application Setup

1. **Clone or Download the project**

2. **Navigate to project directory**:
   ```bash
   cd todo-app
   ```

3. **Build the project**:
   ```bash
   mvn clean install
   ```

4. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```

5. **Application will start on**: `http://localhost:8080`

## API Documentation

### Base URL
```
http://localhost:8080/api
```

### Authentication Endpoints

#### Register New User
```
POST /auth/register
Content-Type: application/json

Request Body:
{
    "username": "johndoe",
    "email": "john@example.com",
    "password": "password123"
}

Response:
{
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "type": "Bearer",
    "id": 1,
    "username": "johndoe",
    "email": "john@example.com",
    "roles": ["MEMBER"]
}
```

#### Login
```
POST /auth/login
Content-Type: application/json

Request Body:
{
    "username": "johndoe",
    "password": "password123"
}

Response:
{
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "type": "Bearer",
    "id": 1,
    "username": "johndoe",
    "email": "john@example.com",
    "roles": ["MEMBER"]
}
```

### Task Endpoints (Requires Authentication)

**Note**: All task endpoints require `Authorization: Bearer {token}` header

#### Create Task
```
POST /tasks
Authorization: Bearer {token}
Content-Type: application/json

Request Body:
{
    "title": "Complete Assignment",
    "description": "Finish Spring Boot project",
    "dueDate": "2024-12-31T23:59:59",
    "priority": "HIGH",
    "category": "Academic",
    "status": "PENDING"
}
```

#### Get All Tasks
```
GET /tasks
Authorization: Bearer {token}
```

#### Get Task by ID
```
GET /tasks/{id}
Authorization: Bearer {token}
```

#### Get Tasks by Status
```
GET /tasks/status/{status}
Authorization: Bearer {token}

Status values: PENDING, IN_PROGRESS, COMPLETED
```

#### Get Tasks by Category
```
GET /tasks/category/{category}
Authorization: Bearer {token}
```

#### Search Tasks
```
GET /tasks/search?keyword=assignment
Authorization: Bearer {token}
```

#### Get Tasks by Date Range
```
GET /tasks/date-range?startDate=2024-01-01T00:00:00&endDate=2024-12-31T23:59:59
Authorization: Bearer {token}
```

#### Get Overdue Tasks
```
GET /tasks/overdue
Authorization: Bearer {token}
```

#### Get Upcoming Tasks
```
GET /tasks/upcoming?hours=24
Authorization: Bearer {token}
```

#### Get All Categories
```
GET /tasks/categories
Authorization: Bearer {token}
```

#### Update Task
```
PUT /tasks/{id}
Authorization: Bearer {token}
Content-Type: application/json

Request Body:
{
    "title": "Updated Title",
    "description": "Updated description",
    "dueDate": "2024-12-31T23:59:59",
    "priority": "MEDIUM",
    "category": "Personal",
    "status": "IN_PROGRESS"
}
```

#### Mark Task as Completed
```
PATCH /tasks/{id}/complete
Authorization: Bearer {token}
```

#### Mark Task as Incomplete
```
PATCH /tasks/{id}/incomplete
Authorization: Bearer {token}
```

#### Delete Task
```
DELETE /tasks/{id}
Authorization: Bearer {token}
```

### Admin Endpoints (Requires ADMIN Role)

#### Get All Users
```
GET /admin/users
Authorization: Bearer {token}
```

#### Get User by ID
```
GET /admin/users/{id}
Authorization: Bearer {token}
```

#### Delete User
```
DELETE /admin/users/{id}
Authorization: Bearer {token}
```

## Design Patterns Used

1. **Repository Pattern**: Abstracts data access logic
2. **Service Layer Pattern**: Encapsulates business logic
3. **DTO Pattern**: Separates internal models from API responses
4. **Dependency Injection**: Core Spring feature for loose coupling
5. **Builder Pattern**: Used in JWT token creation
6. **Strategy Pattern**: Used in Spring Security authentication
7. **Filter Chain Pattern**: Used in JWT authentication filter

## Security Implementation

### Authentication
- JWT-based stateless authentication
- BCrypt password encoding
- Token expiration (24 hours default)

### Authorization
- Role-Based Access Control (RBAC)
- Method-level security with `@PreAuthorize`
- Admin and Member roles with different permissions

### Security Features
- CORS configuration for cross-origin requests
- CSRF protection disabled (stateless API)
- Secure password storage with BCrypt
- Token validation on each request

## Testing the Application

### Using Postman/Insomnia

1. **Register a user**: POST to `/api/auth/register`
2. **Login**: POST to `/api/auth/login` - Save the returned token
3. **Create a task**: POST to `/api/tasks` with Bearer token
4. **Get all tasks**: GET to `/api/tasks` with Bearer token
5. **Test other endpoints** using the Bearer token

### Sample Test Data
```json
{
    "username": "teststudent",
    "email": "test@student.com",
    "password": "test123"
}
```

## Database Schema

### Users Table
- id (Primary Key)
- username (Unique)
- email (Unique)
- password (Encrypted)
- created_at
- updated_at
- account flags (non_expired, non_locked, credentials_non_expired, enabled)

### User_Roles Table
- user_id (Foreign Key)
- role (ADMIN, MEMBER)

### Tasks Table
- id (Primary Key)
- title
- description
- due_date
- priority (LOW, MEDIUM, HIGH, URGENT)
- category
- status (PENDING, IN_PROGRESS, COMPLETED)
- created_at
- updated_at
- completed_at
- user_id (Foreign Key)

## Future Enhancements

- Email notifications for reminders
- Task sharing between users
- Recurring tasks
- Task attachments
- Mobile app integration
- Calendar view
- Task statistics and analytics
- Export tasks to PDF/CSV

## Troubleshooting

### Common Issues

1. **Port 8080 already in use**:
   - Change port in `application.properties`: `server.port=8081`

2. **MySQL connection refused**:
   - Ensure MySQL is running
   - Check credentials in `application.properties`

3. **JWT token errors**:
   - Ensure token is included in Authorization header
   - Format: `Authorization: Bearer {token}`

## Contributors

- Student Name
- Student ID: zz009
- Program: Enterprise Application Development

## License

This project is created for educational purposes as part of the Enterprise Application Development course.
