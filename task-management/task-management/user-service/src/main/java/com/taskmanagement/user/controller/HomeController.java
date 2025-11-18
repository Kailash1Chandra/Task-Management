package com.taskmanagement.user.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
public class HomeController {
    
    @GetMapping("/")
    public Map<String, Object> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("service", "User Service");
        response.put("status", "Running");
        response.put("port", 8082);
        response.put("endpoints", new String[]{
            "GET /api/users",
            "GET /api/users/{id}",
            "POST /api/users",
            "PUT /api/users/{id}",
            "DELETE /api/users/{id}"
        });
        return response;
    }
}
