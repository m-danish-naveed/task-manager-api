# Task Manager API

A production-ready RESTful API built with **Java** and **Spring Boot** for managing tasks — featuring JWT-based authentication, role-aware security, clean layered architecture, and centralized error handling.

![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=flat-square&logo=springboot)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15-336791?style=flat-square&logo=postgresql)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=flat-square&logo=apachemaven)
![Spring Security](https://img.shields.io/badge/Spring_Security-JWT-6DB33F?style=flat-square&logo=springsecurity)

---

## Features

- **JWT Authentication** — Secure stateless auth using JSON Web Tokens via a custom `JwtAuthenticationFilter` and `JwtService`
- **Spring Security Integration** — Fully configured `SecurityConfiguration` with protected routes and custom `CustomUserDetailsService`
- **Task CRUD API** — Create, read, update, and delete tasks through a clean REST interface
- **User Registration & Login** — Handled via `UserController` with duplicate-user protection (`UserAlreadyExistsException`)
- **DTO Layer** — Separate `TaskRequestDto` / `TaskResponseDto` to decouple API contracts from internal entities
- **Global Exception Handling** — Centralized `GlobalExceptionHandler` with structured `ErrorDetails` and `ApiResponse` wrappers
- **Clean Layered Architecture** — Controller → Service → Repository separation with clear responsibilities
- **PostgreSQL Integration** — Persistent storage using Spring Data JPA and Hibernate

---

## Project Structure

```
src/main/java/com/example/task_manager_api/
│
├── Controller/
│   ├── TaskController.java         # Task CRUD endpoints
│   └── UserController.java         # Register & login endpoints
│
├── Dtos/
│   ├── TaskDtos/
│   │   ├── TaskRequestDto.java     # Incoming task payload
│   │   └── TaskResponseDto.java    # Outgoing task response
│   ├── UserDtos/                   # User request/response DTOs
│   └── ApiResponse.java            # Standard API response wrapper
│
├── Entity/
│   ├── Task.java                   # Task entity
│   └── User.java                   # User entity
│
├── Exception/
│   ├── ErrorDetails.java           # Structured error body
│   ├── GlobalExceptionHandler.java # Centralized @ControllerAdvice
│   ├── ResourceNotFoundException.java
│   └── UserAlreadyExistsException.java
│
├── Repository/
│   ├── TaskRepository.java         # JPA repository for Task
│   └── UserRepository.java         # JPA repository for User
│
├── Security/
│   ├── Jwt/
│   │   ├── JwtAuthenticationFilter.java  # Token extraction & validation
│   │   └── JwtService.java               # Token generation & parsing
│   ├── SecurityConfig/
│   │   └── SecurityConfiguration.java    # Security filter chain config
│   └── SecurityWrappers/
│       ├── CustomUserDetails.java         # UserDetails implementation
│       └── CustomUserDetailsService.java  # Loads user from DB
│
├── Service/
│   ├── TaskService.java            # Business logic for tasks
│   └── UserService.java            # Business logic for users
│
└── TaskManagerApiApplication.java  # Application entry point
```

---

## API Endpoints

### User Endpoints (Public)
| Method | Endpoint | Description | Response |
|--------|----------|-------------|----------|
| `POST` | `/api/users/register` | Register a new user | `ApiResponse<UserResponseDto>` |
| `POST` | `/api/users/login` | Authenticate and receive JWT token | `ApiResponse<String>` (JWT) |

### User Endpoints (Protected — JWT required)
| Method | Endpoint | Description | Response |
|--------|----------|-------------|----------|
| `GET` | `/api/users/profile` | Get authenticated user's profile | `ApiResponse<UserResponseDto>` |

### Task Endpoints (Protected — JWT required)
| Method | Endpoint | Description | Response |
|--------|----------|-------------|----------|
| `POST` | `/api/tasks` | Create a new task | `TaskResponseDto` (`201 Created`) |
| `GET` | `/api/tasks/user/{userId}` | Get all tasks for a specific user | `List<TaskResponseDto>` |
| `PATCH` | `/api/tasks/{id}/toggle` | Toggle task completion status | `TaskResponseDto` |
| `DELETE` | `/api/tasks/{id}` | Delete a task | `204 No Content` |

> All protected endpoints require the header: `Authorization: Bearer <your_jwt_token>`

### Sample Request & Response

**POST** `/api/users/login`
```json
// Request
{
  "username": "danish",
  "password": "yourpassword"
}

// Response
{
  "status": 200,
  "message": "User authenticated successfully",
  "data": "eyJhbGciOiJIUzI1NiJ9..."
}
```

**POST** `/api/tasks`
```json
// Request (with Authorization header)
{
  "title": "Complete project documentation",
  "description": "Write README and API docs",
  "userId": 1
}

// Response
{
  "id": 1,
  "title": "Complete project documentation",
  "description": "Write README and API docs",
  "completed": false
}
```

---

## Getting Started

### Prerequisites
- Java 17+
- PostgreSQL
- Maven

### 1. Clone the repository
```bash
git clone https://github.com/m-danish-naveed/task-manager-api.git
cd task-manager-api
```

### 2. Configure the database

Create a PostgreSQL database:
```sql
CREATE DATABASE taskmanager;
```

Update `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/taskmanager
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update

app.jwt.secret=your_jwt_secret_key
app.jwt.expiration=86400000
```

### 3. Run the application
```bash
./mvnw spring-boot:run
```

API will be available at `http://localhost:8080`

---

## Architecture Decisions

| Decision | Reason |
|----------|--------|
| DTO separation | Prevents exposing internal entity structure in API responses |
| Global exception handler | Consistent error format across all endpoints |
| Custom UserDetails | Allows loading user-specific data (ID, roles) into the security context |
| Stateless JWT auth | No server-side session storage — scales horizontally |

---

## Roadmap

- [ ] Swagger / OpenAPI documentation
- [ ] Task priority levels (Low / Medium / High)
- [ ] Task due dates and reminders
- [ ] Task status tracking (Todo / In Progress / Done)
- [ ] Docker + docker-compose support
- [ ] CI/CD pipeline with GitHub Actions
- [ ] Frontend (React or Angular)

---

## Author

**Muhammad Danish Naveed**
[GitHub](https://github.com/m-danish-naveed)
