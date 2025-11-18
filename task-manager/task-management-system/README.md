# Task Management System

A comprehensive task management system built with Spring Boot for organizing projects, assigning tasks to users, and tracking progress.

## Features

- Project Management (CRUD operations)
- User Management (CRUD operations)
- Task Management with assignment and status tracking
- H2 In-Memory Database
- Spring Boot Actuator for monitoring
- RESTful API endpoints

## Technologies Used

- Spring Boot 3.2.0
- Spring Data JPA
- H2 Database
- Lombok
- Spring Boot Actuator
- Maven

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+

### Running the Application

1. Navigate to the project directory:
```bash
cd task-management-system
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8081`

### Accessing H2 Console

- URL: `http://localhost:8081/h2-console`
- JDBC URL: `jdbc:h2:mem:taskdb`
- Username: `sa`
- Password: (leave empty)

### Actuator Endpoints

- Health: `http://localhost:8081/actuator/health`
- Info: `http://localhost:8081/actuator/info`
- Metrics: `http://localhost:8081/actuator/metrics`

## API Endpoints

### Project Endpoints

- `POST /api/projects` - Create a new project
- `GET /api/projects` - Get all projects
- `GET /api/projects/{id}` - Get project by ID
- `PUT /api/projects/{id}` - Update project
- `DELETE /api/projects/{id}` - Delete project
- `GET /api/projects/search?name={name}` - Search projects by name

### User Endpoints

- `POST /api/users` - Create a new user
- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user
- `GET /api/users/email/{email}` - Get user by email

### Task Endpoints

- `POST /api/tasks` - Create a new task
- `GET /api/tasks` - Get all tasks
- `GET /api/tasks/{id}` - Get task by ID
- `PUT /api/tasks/{id}` - Update task
- `DELETE /api/tasks/{id}` - Delete task
- `PUT /api/tasks/{id}/assign` - Assign task to user
- `PUT /api/tasks/{id}/status` - Update task status
- `GET /api/tasks/project/{projectId}` - Get tasks by project
- `GET /api/tasks/user/{userId}` - Get tasks by user
- `GET /api/tasks/status/{status}` - Get tasks by status

### Task Status Values

- `TODO`
- `IN_PROGRESS`
- `COMPLETED`
- `CANCELLED`

## Sample API Requests

See POSTMAN_COLLECTION.md for detailed examples.

## Project Structure

```
task-management-system/
├── src/
│   ├── main/
│   │   ├── java/com/taskmanagement/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── TaskManagementApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
└── pom.xml
```
