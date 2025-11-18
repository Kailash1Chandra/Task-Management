package com.taskmanagement.dto;

import com.taskmanagement.entity.Task;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskDTO {
    private Long id;
    private String title;
    private String description;
    private Task.TaskStatus status;
    private LocalDate dueDate;
    private Long projectId;
    private String projectName;
    private Long assignedUserId;
    private String assignedUserName;
}
