# Task Management System - Microservices Architecture

A microservices-based task management system with three independent services for managing projects, users, and tasks.

## Architecture

### Services
- **Project Service** (Port 8081): Manages projects
- **User Service** (Port 8082): Manages users
- **Task Service** (Port 8083): Manages tasks with inter-service communication

### Databases
- **project-db** (Port 5432): PostgreSQL for Project Service
- **user-db** (Port 5433): PostgreSQL for User Service
- **task-db** (Port 5434): PostgreSQL for Task Service
- **PGAdmin** (Port 5050): Database management UI

## Prerequisites
- Docker and Docker Compose
- Java 21 (for local development)
- Maven 3.9+ (for local development)

## Quick Start

### Using Docker Compose
```bash
# Start all services (recommended)
start-services-detached.bat

# Or manually with Docker Compose
docker compose up -d

# Stop all services
docker compose down

# Clean restart (removes all data)
docker compose down -v
start-services-detached.bat

# View logs
docker compose logs -f

# View specific service logs
docker compose logs -f project-service
docker compose logs -f user-service
docker compose logs -f task-service
```

### Access Points
- Project Service: http://localhost:8081
- User Service: http://localhost:8082
- Task Service: http://localhost:8083
- PGAdmin: http://localhost:5050 (admin@taskmanagement.com / admin)

### Health Checks
- Project Service: http://localhost:8081/actuator/health
- User Service: http://localhost:8082/actuator/health
- Task Service: http://localhost:8083/actuator/health

## API Endpoints

### Project Service
- GET /api/projects - Get all projects
- GET /api/projects/{id} - Get project by ID
- POST /api/projects - Create project
- PUT /api/projects/{id} - Update project
- DELETE /api/projects/{id} - Delete project

### User Service
- GET /api/users - Get all users
- GET /api/users/{id} - Get user by ID
- POST /api/users - Create user
- PUT /api/users/{id} - Update user
- DELETE /api/users/{id} - Delete user

### Task Service
- GET /api/tasks - Get all tasks
- GET /api/tasks/{id} - Get task by ID
- GET /api/tasks/{id}/details - Get task with project and user details
- GET /api/tasks/project/{projectId} - Get tasks by project
- GET /api/tasks/user/{userId} - Get tasks by user
- POST /api/tasks - Create task
- PUT /api/tasks/{id} - Update task
- DELETE /api/tasks/{id} - Delete task

## PGAdmin - Database Management

### Access PGAdmin
1. Open browser: http://localhost:5050
2. Login: `admin@taskmanagement.com` / `admin`
3. **All three databases are pre-configured automatically!**
   - Expand "Task Management" group in left sidebar
   - Project Database, User Database, and Task Database are ready to use
   - No manual configuration needed!

### Database Details
| Database | Host | Port | Username | Password |
|----------|------|------|----------|----------|
| Project DB | localhost (or project-db) | 5432 | projectuser | projectpass |
| User DB | localhost (or user-db) | 5433 | useruser | userpass |
| Task DB | localhost (or task-db) | 5434 | taskuser | taskpass |

### Using PGAdmin
- **View Tables**: Expand Server → Database → Schemas → public → Tables
- **Run Queries**: Right-click database → Query Tool
- **View Data**: Right-click table → View/Edit Data → All Rows
- **Export Data**: Right-click table → Import/Export
3. Add servers:
   - Project DB: project-db:5432 (projectuser/projectpass)
   - User DB: user-db:5432 (useruser/userpass)
   - Task DB: task-db:5432 (taskuser/taskpass)

## Example API Calls

### Create a Project
```bash
curl -X POST http://localhost:8081/api/projects \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"Website Redesign\",\"description\":\"Redesign company website\",\"startDate\":\"2025-01-01\",\"endDate\":\"2025-06-30\"}"
```

### Create a User
```bash
curl -X POST http://localhost:8082/api/users \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"John Doe\",\"role\":\"Developer\",\"email\":\"john@example.com\"}"
```

### Create a Task
```bash
curl -X POST http://localhost:8083/api/tasks \
  -H "Content-Type: application/json" \
  -d "{\"title\":\"Design homepage\",\"status\":\"TODO\",\"dueDate\":\"2025-02-15\",\"projectId\":1,\"assignedUserId\":1}"
```

### Get Task Details (with inter-service data)
```bash
curl http://localhost:8083/api/tasks/1/details
```

## Local Development

### Build individual services
```bash
cd project-service
mvn clean package

cd ../user-service
mvn clean package

cd ../task-service
mvn clean package
```

### Run locally (requires PostgreSQL)
```bash
# Start databases only
docker-compose up project-db user-db task-db pgadmin

# Run services
cd project-service && mvn spring-boot:run
cd user-service && mvn spring-boot:run
cd task-service && mvn spring-boot:run
```

## Features
- Microservices architecture with service isolation
- Inter-service REST communication
- Separate PostgreSQL databases per service
- Docker containerization
- Spring Boot Actuator for monitoring
- PGAdmin with auto-configured databases
- Persistent data storage with Docker volumes
- Health checks for proper startup order

## IntelliJ IDEA Setup

### Mark Source Roots
For each microservice, mark the `src/main/java` folder as Source Root:
1. Right-click on `project-service/src/main/java`
2. Select **"Mark Directory as"** → **"Sources Root"**
3. Repeat for `user-service/src/main/java` and `task-service/src/main/java`

### Run Locally (Without Docker)
```bash
# Start only databases
docker compose up -d project-db user-db task-db pgadmin

# Run services in IntelliJ
# Main classes:
# - com.taskmanagement.project.ProjectServiceApplication
# - com.taskmanagement.user.UserServiceApplication
# - com.taskmanagement.task.TaskServiceApplication
```

## Troubleshooting

### Services Not Starting?
```bash
# Check container status
docker compose ps

# View logs for errors
docker compose logs project-service
docker compose logs user-service
docker compose logs task-service

# Ensure databases exist
.\ensure-databases.bat

# Clean restart
docker compose down -v
start-services-detached.bat
```

### Port Already in Use?
```bash
# Find process using port
netstat -ano | findstr :8081

# Kill process (replace PID)
taskkill /PID <PID> /F
```

### Database Connection Issues?
```bash
# Verify databases exist
docker exec project-db psql -U projectuser -d postgres -c "\l"
docker exec user-db psql -U useruser -d postgres -c "\l"
docker exec task-db psql -U taskuser -d postgres -c "\l"

# Create databases if needed
.\ensure-databases.bat
```

## Quick Commands Reference

```bash
# Check all containers
docker compose ps

# Restart a service
docker compose restart project-service

# Stop and remove everything
docker compose down -v

# View real-time logs
docker compose logs -f

# Execute SQL in database
docker exec -it project-db psql -U projectuser -d projectdb

# Test APIs
.\test-api.bat
```
