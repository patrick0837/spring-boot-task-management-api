# Task Management REST API

A secure backend REST API built with Java and Spring Boot for managing user-specific tasks.

The application includes user registration, BCrypt password hashing, JWT authentication, Spring Security, MySQL persistence, request validation, centralized exception handling, and Swagger/OpenAPI documentation.

## Features

- User registration
- User login
- BCrypt password hashing
- JWT authentication
- Spring Security
- User-specific task authorization
- Create tasks
- View all tasks
- View task by ID
- Update tasks
- Delete tasks
- Task status management
- Request validation
- Global exception handling
- Swagger / OpenAPI documentation
- MySQL database integration
- Spring Data JPA / Hibernate

## Tech Stack

- Java 17
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- JWT
- BCrypt
- MySQL
- Maven
- Jakarta Validation
- Swagger / OpenAPI
- Lombok

## API Endpoints

### Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Login and receive a JWT token |

### Tasks

All task endpoints require JWT authentication.

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/tasks` | Get all tasks belonging to the authenticated user |
| GET | `/api/tasks/{id}` | Get a task by ID |
| POST | `/api/tasks` | Create a new task |
| PUT | `/api/tasks/{id}` | Update an existing task |
| DELETE | `/api/tasks/{id}` | Delete a task |

## Authentication

After successful login, the API returns a JWT token.

Example response:

```json
{
  "message": "Login successful",
  "email": "user@example.com",
  "role": "USER",
  "token": "your-jwt-token"
}
```

Use the token in protected requests:

```http
Authorization: Bearer your-jwt-token
```

## Example Task Request

```json
{
  "title": "Complete backend project",
  "description": "Finish the Spring Boot Task Management API",
  "status": "TODO"
}
```

Available task statuses:

```text
TODO
IN_PROGRESS
DONE
```

## Validation

The API validates incoming requests.

For example, an empty task title returns:

```json
{
  "status": 400,
  "message": "Validation failed",
  "errors": {
    "title": "Title is required"
  }
}
```

## Security

The application uses:

- BCrypt for password hashing
- JWT for stateless authentication
- Spring Security for endpoint protection
- User-based task ownership checks

Authenticated users can only access tasks that belong to their own account.

## Environment Variables

The application requires the following environment variables:

```text
DB_USERNAME
DB_PASSWORD
JWT_SECRET
```

Example:

```text
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
JWT_SECRET=your_secure_jwt_secret
```

Do not commit real credentials or secrets to source control.

## Database Configuration

The application uses MySQL.

Create the database before running the application:

```sql
CREATE DATABASE taskmanager_db;
```

The application connects using:

```text
jdbc:mysql://localhost:3306/taskmanager_db
```

Hibernate automatically creates and updates the required tables.

## Running the Application

### 1. Clone the repository

```bash
git clone <repository-url>
```

### 2. Configure environment variables

Set the following environment variables:

```text
DB_USERNAME
DB_PASSWORD
JWT_SECRET
```

### 3. Run the project

On Windows:

```bash
mvnw.cmd spring-boot:run
```

Or, if Maven is installed globally:

```bash
mvn spring-boot:run
```

The application runs on:

```text
http://localhost:8081
```

## Swagger / OpenAPI

Swagger UI is available at:

```text
http://localhost:8081/swagger-ui.html
```

OpenAPI JSON documentation is available at:

```text
http://localhost:8081/v3/api-docs
```

Swagger supports JWT Bearer authentication through the **Authorize** button.

## Screenshots

### Swagger API Overview

![Swagger API Overview](docs/swagger-overview.png)

### JWT Protected Task Endpoint

![JWT Protected Task Endpoint](docs/swagger-jwt-tasks.png)

## Project Structure

```text
src/main/java/com/suyang/taskmanager

├── config
│   ├── OpenApiConfig
│   └── SecurityConfig
│
├── controller
│   ├── AuthController
│   └── TaskController
│
├── dto
│   ├── AuthResponse
│   ├── TaskRequest
│   └── TaskResponse
│
├── entity
│   ├── Task
│   ├── TaskStatus
│   └── User
│
├── exception
│   └── GlobalExceptionHandler
│
├── repository
│   ├── TaskRepository
│   └── UserRepository
│
├── security
│   ├── JwtAuthenticationFilter
│   └── JwtService
│
└── service
    ├── TaskService
    └── UserService
```

## Key Backend Concepts Demonstrated

This project demonstrates practical experience with:

- REST API design
- Layered backend architecture
- Authentication and authorization
- JWT security
- Relational database persistence
- Spring Data JPA
- Hibernate
- DTOs
- Request validation
- Centralized exception handling
- API documentation
- Secure configuration using environment variables

## Future Improvements

Possible future improvements include:

- Automated unit tests
- Integration tests
- Docker / Docker Compose
- Pagination and filtering
- Refresh tokens
- Role-based authorization
- CI/CD pipeline
- Cloud deployment

## Author

Suyang Liu