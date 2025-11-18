package com.taskmanagement.task.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String title;
    
    private String status;
    
    @Column(name = "due_date")
    private LocalDate dueDate;
    
    @Column(name = "project_id")
    private Long projectId;
    
    @Column(name = "assigned_user_id")
    private Long assignedUserId;
}
