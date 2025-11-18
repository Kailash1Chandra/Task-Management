package com.taskmanagement.task.service;

import com.taskmanagement.task.dto.TaskDetailsDTO;
import com.taskmanagement.task.entity.Task;
import com.taskmanagement.task.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;
    private final RestTemplate restTemplate;
    
    @Value("${services.project.url}")
    private String projectServiceUrl;
    
    @Value("${services.user.url}")
    private String userServiceUrl;
    
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
    
    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }
    
    public TaskDetailsDTO getTaskDetails(Long id) {
        Task task = taskRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Task not found"));
        
        TaskDetailsDTO details = new TaskDetailsDTO();
        details.setId(task.getId());
        details.setTitle(task.getTitle());
        details.setStatus(task.getStatus());
        details.setDueDate(task.getDueDate());
        
        // Fetch project details
        if (task.getProjectId() != null) {
            try {
                String projectUrl = projectServiceUrl + "/api/projects/" + task.getProjectId();
                TaskDetailsDTO.ProjectDTO project = restTemplate.getForObject(projectUrl, TaskDetailsDTO.ProjectDTO.class);
                details.setProject(project);
            } catch (Exception e) {
                System.err.println("Failed to fetch project: " + e.getMessage());
            }
        }
        
        // Fetch user details
        if (task.getAssignedUserId() != null) {
            try {
                String userUrl = userServiceUrl + "/api/users/" + task.getAssignedUserId();
                TaskDetailsDTO.UserDTO user = restTemplate.getForObject(userUrl, TaskDetailsDTO.UserDTO.class);
                details.setAssignedUser(user);
            } catch (Exception e) {
                System.err.println("Failed to fetch user: " + e.getMessage());
            }
        }
        
        return details;
    }
    
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }
    
    public Task updateTask(Long id, Task taskDetails) {
        Task task = taskRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Task not found"));
        task.setTitle(taskDetails.getTitle());
        task.setStatus(taskDetails.getStatus());
        task.setDueDate(taskDetails.getDueDate());
        task.setProjectId(taskDetails.getProjectId());
        task.setAssignedUserId(taskDetails.getAssignedUserId());
        return taskRepository.save(task);
    }
    
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
    
    public List<Task> getTasksByProject(Long projectId) {
        return taskRepository.findByProjectId(projectId);
    }
    
    public List<Task> getTasksByUser(Long userId) {
        return taskRepository.findByAssignedUserId(userId);
    }
}
