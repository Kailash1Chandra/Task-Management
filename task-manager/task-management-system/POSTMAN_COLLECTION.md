# Postman Collection - Task Management System

## Base URL
```
http://localhost:8081
```

## 1. Project APIs

### Create Project
```
POST /api/projects
Content-Type: application/json

{
  "name": "Website Redesign",
  "description": "Complete redesign of company website",
  "startDate": "2025-01-01",
  "endDate": "2025-06-30"
}
```

### Get All Projects
```
GET /api/projects
```

### Get Project by ID
```
GET /api/projects/1
```

### Update Project
```
PUT /api/projects/1
Content-Type: application/json

{
  "name": "Website Redesign - Updated",
  "description": "Complete redesign with new features",
  "startDate": "2025-01-01",
  "endDate": "2025-07-31"
}
```

### Delete Project
```
DELETE /api/projects/1
```

### Search Projects
```
GET /api/projects/search?name=Website
```

## 2. User APIs

### Create User
```
POST /api/users
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "role": "Developer"
}
```

### Get All Users
```
GET /api/users
```

### Get User by ID
```
GET /api/users/1
```

### Update User
```
PUT /api/users/1
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "role": "Senior Developer"
}
```

### Delete User
```
DELETE /api/users/1
```

### Get User by Email
```
GET /api/users/email/john.doe@example.com
```

## 3. Task APIs

### Create Task
```
POST /api/tasks
Content-Type: application/json

{
  "title": "Design Homepage",
  "description": "Create mockups for new homepage",
  "status": "TODO",
  "dueDate": "2025-02-15",
  "projectId": 1,
  "assignedUserId": 1
}
```

### Get All Tasks
```
GET /api/tasks
```

### Get Task by ID
```
GET /api/tasks/1
```

### Update Task
```
PUT /api/tasks/1
Content-Type: application/json

{
  "title": "Design Homepage - Updated",
  "description": "Create mockups and prototypes",
  "status": "IN_PROGRESS",
  "dueDate": "2025-02-20",
  "projectId": 1
}
```

### Delete Task
```
DELETE /api/tasks/1
```

### Assign Task to User
```
PUT /api/tasks/1/assign
Content-Type: application/json

{
  "userId": 2
}
```

### Update Task Status
```
PUT /api/tasks/1/status
Content-Type: application/json

{
  "status": "COMPLETED"
}
```

### Get Tasks by Project
```
GET /api/tasks/project/1
```

### Get Tasks by User
```
GET /api/tasks/user/1
```

### Get Tasks by Status
```
GET /api/tasks/status/TODO
```

## Testing Flow

1. **Create Users**
   - Create 2-3 users with different roles

2. **Create Projects**
   - Create 1-2 projects

3. **Create Tasks**
   - Create multiple tasks for projects
   - Assign some tasks to users

4. **Update Task Status**
   - Change task status from TODO to IN_PROGRESS
   - Mark some tasks as COMPLETED

5. **Query Tasks**
   - Get tasks by project
   - Get tasks by user
   - Get tasks by status

6. **Reassign Tasks**
   - Use assign endpoint to change task assignment

## Status Values
- `TODO`
- `IN_PROGRESS`
- `COMPLETED`
- `CANCELLED`
