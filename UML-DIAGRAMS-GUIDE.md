# UML Diagrams for To-Do Application

## 1. Use Case Diagram

### Actors:
- **Student (Member)**: Regular user with task management capabilities
- **Admin**: User with administrative privileges

### Use Cases:

**Authentication:**
- Register Account
- Login to System

**Task Management (Student):**
- Create Task
- View Tasks
- Update Task
- Delete Task
- Mark Task as Complete
- Mark Task as Incomplete
- Search Tasks by Keyword
- Filter Tasks by Category
- Filter Tasks by Status
- Filter Tasks by Date Range
- View Overdue Tasks
- View Upcoming Tasks
- View Task Categories

**User Management (Admin):**
- View All Users
- View User Details
- Delete User

### Relationships:
- Student <<extends>> Authentication
- Admin <<extends>> Authentication
- Admin <<includes>> Task Management (can do everything Student can)

---

## 2. Class Diagram

### Entity Classes:

**User**
```
+--------------------+
|       User         |
+--------------------+
| - id: Long         |
| - username: String |
| - email: String    |
| - password: String |
| - roles: Set<Role> |
| - createdAt: LocalDateTime |
| - updatedAt: LocalDateTime |
| - tasks: List<Task> |
+--------------------+
| + getAuthorities() |
| + isEnabled()      |
+--------------------+
```

**Task**
```
+--------------------+
|       Task         |
+--------------------+
| - id: Long         |
| - title: String    |
| - description: String |
| - dueDate: LocalDateTime |
| - priority: Priority |
| - category: String |
| - status: TaskStatus |
| - createdAt: LocalDateTime |
| - updatedAt: LocalDateTime |
| - completedAt: LocalDateTime |
| - user: User       |
+--------------------+
```

**Enums:**
- Role: {ADMIN, MEMBER}
- Priority: {LOW, MEDIUM, HIGH, URGENT}
- TaskStatus: {PENDING, IN_PROGRESS, COMPLETED}

### Controller Classes:

**AuthController**
- +register(RegisterRequest): ResponseEntity
- +login(LoginRequest): ResponseEntity

**TaskController**
- +createTask(TaskRequest): ResponseEntity
- +getAllTasks(): ResponseEntity
- +getTaskById(Long): ResponseEntity
- +updateTask(Long, TaskRequest): ResponseEntity
- +deleteTask(Long): ResponseEntity
- +markAsCompleted(Long): ResponseEntity
- +searchTasks(String): ResponseEntity
- +filterByCategory(String): ResponseEntity

**AdminController**
- +getAllUsers(): ResponseEntity
- +getUserById(Long): ResponseEntity
- +deleteUser(Long): ResponseEntity

### Service Classes:

**AuthService**
- +register(RegisterRequest): AuthResponse
- +login(LoginRequest): AuthResponse

**TaskService**
- +createTask(TaskRequest): TaskResponse
- +getAllTasks(): List<TaskResponse>
- +getTaskById(Long): TaskResponse
- +updateTask(Long, TaskRequest): TaskResponse
- +deleteTask(Long): void
- +markTaskAsCompleted(Long): TaskResponse
- +searchTasks(String): List<TaskResponse>
- +getTasksByCategory(String): List<TaskResponse>

### Repository Interfaces:

**UserRepository**
- +findByUsername(String): Optional<User>
- +findByEmail(String): Optional<User>
- +existsByUsername(String): Boolean
- +existsByEmail(String): Boolean

**TaskRepository**
- +findByUser(User): List<Task>
- +findByUserAndStatus(User, TaskStatus): List<Task>
- +findByUserAndCategory(User, String): List<Task>
- +searchByKeyword(User, String): List<Task>
- +findOverdueTasks(User, LocalDateTime): List<Task>

### Relationships:
- User "1" ---- "*" Task (One-to-Many)
- User "*" ---- "*" Role (Many-to-Many through user_roles)
- Controller --> Service (Dependency)
- Service --> Repository (Dependency)
- Repository --> Entity (Manages)

---

## 3. Sequence Diagram: User Registration

```
Actor: User
Frontend -> AuthController: POST /api/auth/register
AuthController -> AuthService: register(RegisterRequest)
AuthService -> UserRepository: existsByUsername(username)
UserRepository -> Database: SELECT * FROM users WHERE username = ?
Database --> UserRepository: false
UserRepository --> AuthService: false
AuthService -> PasswordEncoder: encode(password)
PasswordEncoder --> AuthService: encodedPassword
AuthService -> User: new User(username, email, encodedPassword)
AuthService -> UserRepository: save(user)
UserRepository -> Database: INSERT INTO users
Database --> UserRepository: saved user
UserRepository --> AuthService: saved user
AuthService -> JwtUtil: generateToken(user)
JwtUtil --> AuthService: JWT token
AuthService -> AuthResponse: new AuthResponse(token, user info)
AuthService --> AuthController: AuthResponse
AuthController --> Frontend: HTTP 201 Created + AuthResponse
```

---

## 4. Sequence Diagram: User Login

```
Actor: User
Frontend -> AuthController: POST /api/auth/login
AuthController -> AuthenticationManager: authenticate(credentials)
AuthenticationManager -> UserDetailsService: loadUserByUsername(username)
UserDetailsService -> UserRepository: findByUsername(username)
UserRepository -> Database: SELECT * FROM users WHERE username = ?
Database --> UserRepository: user data
UserRepository --> UserDetailsService: User object
UserDetailsService --> AuthenticationManager: UserDetails
AuthenticationManager -> PasswordEncoder: matches(rawPassword, encodedPassword)
PasswordEncoder --> AuthenticationManager: true
AuthenticationManager --> AuthController: Authentication object
AuthController -> JwtUtil: generateToken(user)
JwtUtil --> AuthController: JWT token
AuthController -> AuthResponse: new AuthResponse(token, user info)
AuthController --> Frontend: HTTP 200 OK + AuthResponse
```

---

## 5. Sequence Diagram: Create Task

```
Actor: User (authenticated)
Frontend -> JwtAuthenticationFilter: POST /api/tasks + JWT Token
JwtAuthenticationFilter -> JwtUtil: validateToken(token)
JwtUtil --> JwtAuthenticationFilter: valid
JwtAuthenticationFilter -> SecurityContext: setAuthentication(user)
JwtAuthenticationFilter -> TaskController: createTask(TaskRequest)
TaskController -> TaskService: createTask(TaskRequest)
TaskService -> SecurityContext: getCurrentUser()
SecurityContext --> TaskService: current user
TaskService -> Task: new Task(taskRequest data)
TaskService -> TaskRepository: save(task)
TaskRepository -> Database: INSERT INTO tasks
Database --> TaskRepository: saved task
TaskRepository --> TaskService: saved task
TaskService -> TaskResponse: convertToResponse(task)
TaskService --> TaskController: TaskResponse
TaskController --> Frontend: HTTP 201 Created + TaskResponse
```

---

## 6. Sequence Diagram: Search Tasks

```
Actor: User (authenticated)
Frontend -> JwtAuthenticationFilter: GET /api/tasks/search?keyword=exam + JWT Token
JwtAuthenticationFilter -> JwtUtil: validateToken(token)
JwtUtil --> JwtAuthenticationFilter: valid
JwtAuthenticationFilter -> TaskController: searchTasks(keyword)
TaskController -> TaskService: searchTasks(keyword)
TaskService -> SecurityContext: getCurrentUser()
SecurityContext --> TaskService: current user
TaskService -> TaskRepository: searchByKeyword(user, keyword)
TaskRepository -> Database: SELECT * FROM tasks WHERE user_id = ? AND (title LIKE ? OR description LIKE ?)
Database --> TaskRepository: List<Task>
TaskRepository --> TaskService: List<Task>
TaskService -> TaskResponse: convertToResponseList(tasks)
TaskService --> TaskController: List<TaskResponse>
TaskController --> Frontend: HTTP 200 OK + List<TaskResponse>
```

---

## 7. Entity-Relationship Diagram (ERD)

```
+------------------+         +------------------+         +------------------+
|      Users       |         |   User_Roles     |         |      Tasks       |
+------------------+         +------------------+         +------------------+
| PK: id          |<------+ | PK,FK: user_id   |       +>| PK: id          |
| username (UK)    |         | PK: role         |       | | title           |
| email (UK)       |         +------------------+       | | description     |
| password         |                                    | | due_date        |
| account_non_...  |                                    | | priority        |
| created_at       |                                    | | category        |
| updated_at       |                                    | | status          |
+------------------+                                    | | created_at      |
                                                        | | updated_at      |
                                                        | | completed_at    |
                                                        | | FK: user_id     |
                                                        +------------------+

Relationships:
- Users (1) ---- (*) Tasks: One user can have many tasks
- Users (*) ---- (*) Roles: Many-to-many through User_Roles junction table
```

---

## 8. Component Diagram

```
+------------------------------------------------------------------+
|                        Spring Boot Application                    |
+------------------------------------------------------------------+
|                                                                  |
|  +------------------------+     +------------------------+        |
|  |  Presentation Layer    |     |   Security Layer       |        |
|  +------------------------+     +------------------------+        |
|  | - AuthController       |     | - JwtAuthFilter        |        |
|  | - TaskController       |     | - JwtUtil              |        |
|  | - AdminController      |     | - SecurityConfig       |        |
|  +------------------------+     +------------------------+        |
|               |                           |                       |
|               v                           v                       |
|  +----------------------------------------------------+          |
|  |              Business Logic Layer                   |          |
|  +----------------------------------------------------+          |
|  | - AuthService                                       |          |
|  | - TaskService                                       |          |
|  | - CustomUserDetailsService                          |          |
|  +----------------------------------------------------+          |
|               |                                                   |
|               v                                                   |
|  +----------------------------------------------------+          |
|  |              Data Access Layer                      |          |
|  +----------------------------------------------------+          |
|  | - UserRepository                                    |          |
|  | - TaskRepository                                    |          |
|  +----------------------------------------------------+          |
|               |                                                   |
+---------------|---------------------------------------------------+
                |
                v
    +----------------------+
    |   MySQL Database     |
    +----------------------+
    | - users              |
    | - user_roles         |
    | - tasks              |
    +----------------------+
```

---

## 9. Deployment Diagram

```
+----------------------------------+
|        Client Device             |
|  (Browser / Postman / Mobile)    |
+----------------------------------+
              |
              | HTTP/HTTPS
              v
+----------------------------------+
|      Application Server          |
|    (Embedded Tomcat 9.x)         |
+----------------------------------+
|   Spring Boot Application        |
|   - REST API Endpoints           |
|   - JWT Authentication           |
|   - Business Logic               |
|   Port: 8080                     |
+----------------------------------+
              |
              | JDBC
              v
+----------------------------------+
|      Database Server             |
|        (MySQL 8.0+)              |
+----------------------------------+
|   Database: todo_db              |
|   - users table                  |
|   - user_roles table             |
|   - tasks table                  |
|   Port: 3306                     |
+----------------------------------+
```

---

## 10. Activity Diagram: Task Creation Flow

```
START
  |
  v
[User Authenticated?] --No--> [Redirect to Login] --> END
  |
  Yes
  v
[Fill Task Form]
  |
  v
[Validate Input]
  |
  v
[Valid?] --No--> [Show Error Message] --> [Fill Task Form]
  |
  Yes
  v
[Submit to Server]
  |
  v
[Verify JWT Token]
  |
  v
[Token Valid?] --No--> [Return 401 Unauthorized] --> END
  |
  Yes
  v
[Get Current User]
  |
  v
[Create Task Entity]
  |
  v
[Save to Database]
  |
  v
[Success?] --No--> [Return Error] --> END
  |
  Yes
  v
[Return Task Response]
  |
  v
[Display Success Message]
  |
  v
END
```

---

## Diagram Creation Tools

You can create these diagrams using:
- **draw.io (diagrams.net)**: Free online diagramming tool
- **Lucidchart**: Professional diagramming software
- **StarUML**: Open-source UML tool
- **PlantUML**: Text-based UML diagram generator
- **Visual Paradigm**: Comprehensive UML tool

## Including in Report

1. Create actual diagrams using any of the tools above
2. Export as PNG or SVG images
3. Insert into your Word document
4. Reference diagrams in the text: "As shown in Figure 2.1, the Use Case Diagram..."
5. Number all diagrams sequentially
6. Add captions below each diagram

---

**Note:** These are textual representations. For your actual report, create visual diagrams using proper UML notation and diagramming tools.
