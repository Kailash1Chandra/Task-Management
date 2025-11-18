package com.taskmanagement.project.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
public class HomeController {
    
    @GetMapping("/")
    public Map<String, Object> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("service", "Project Service");
        response.put("status", "Running");
        response.put("port", 8081);
        response.put("endpoints", new String[]{
            "GET /api/projects",
            "GET /api/projects/{id}",
            "POST /api/projects",
            "PUT /api/projects/{id}",
            "DELETE /api/projects/{id}"
        });
        return response;
    }
}
