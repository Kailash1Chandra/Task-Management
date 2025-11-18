# Quick Start Guide - Task Management System

## Application Status
✅ **RUNNING** on http://localhost:8081

## Quick Access Links
- **API Base:** http://localhost:8081
- **H2 Console:** http://localhost:8081/h2-console
- **Health Check:** http://localhost:8081/actuator/health
- **Actuator:** http://localhost:8081/actuator

## H2 Database Access
- **JDBC URL:** jdbc:h2:mem:taskdb
- **Username:** sa
- **Password:** (leave empty)

## Quick Test Commands

### Create a User
```powershell
Invoke-RestMethod -Uri "http://localhost:8081/api/users" -Method Post -Body '{"name":"Test User","email":"test@example.com","role":"Developer"}' -ContentType "application/json"
```

### Create a Project
```powershell
Invoke-RestMethod -Uri "http://localhost:8081/api/projects" -Method Post -Body '{"name":"Test Project","description":"Test Description","startDate":"2025-01-01","endDate":"2025-12-31"}' -ContentType "application/json"
```

### Create a Task
```powershell
Invoke-RestMethod -Uri "http://localhost:8081/api/tasks" -Method Post -Body '{"title":"Test Task","description":"Test Description","status":"TODO","dueDate":"2025-12-31","projectId":1,"assignedUserId":1}' -ContentType "application/json"
```

### Get All Users
```powershell
Invoke-RestMethod -Uri "http://localhost:8081/api/users" -Method Get
```

### Get All Projects
```powershell
Invoke-RestMethod -Uri "http://localhost:8081/api/projects" -Method Get
```

### Get All Tasks
```powershell
Invoke-RestMethod -Uri "http://localhost:8081/api/tasks" -Method Get
```

### Assign Task to User
```powershell
Invoke-RestMethod -Uri "http://localhost:8081/api/tasks/1/assign" -Method Put -Body '{"userId":1}' -ContentType "application/json"
```

### Update Task Status
```powershell
Invoke-RestMethod -Uri "http://localhost:8081/api/tasks/1/status" -Method Put -Body '{"status":"IN_PROGRESS"}' -ContentType "application/json"
```

## Task Status Values
- `TODO`
- `IN_PROGRESS`
- `COMPLETED`
- `CANCELLED`

## Sample Data Already Created
- **Users:** 3 (John Doe, Jane Smith, Bob Wilson)
- **Projects:** 2 (Website Redesign, Mobile App Development)
- **Tasks:** 3 (Design Homepage, Develop Backend API, Setup Mobile Project)

## Documentation Files
- **README.md** - Complete project documentation
- **POSTMAN_COLLECTION.md** - All API endpoints with examples
- **TEST_RESULTS.md** - Comprehensive test results
- **PROJECT_SUMMARY.md** - Project overview and architecture
- **QUICK_START.md** - This file

## Stop the Application
To stop the running application, press `Ctrl+C` in the terminal where it's running.

## Restart the Application
```bash
cd task-management-system
mvn spring-boot:run
```

## Build the Application
```bash
mvn clean install
```

## Run Tests (when added)
```bash
mvn test
```

---

**Note:** The application uses an in-memory H2 database. All data will be lost when the application stops.
