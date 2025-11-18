package com.taskmanagement.task.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
public class HomeController {
    
    @GetMapping("/")
    public Map<String, Object> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("service", "Task Service");
        response.put("status", "Running");
        response.put("port", 8083);
        response.put("endpoints", new String[]{
            "GET /api/tasks",
            "GET /api/tasks/{id}",
            "GET /api/tasks/{id}/details",
            "GET /api/tasks/project/{projectId}",
            "GET /api/tasks/user/{userId}",
            "POST /api/tasks",
            "PUT /api/tasks/{id}",
            "DELETE /api/tasks/{id}"
        });
        return response;
    }
}
