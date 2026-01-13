package com.todoapp.dto;

import com.todoapp.model.Priority;
import com.todoapp.model.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponse {
    
    private Long id;
    private String title;
    private String description;
    private LocalDateTime dueDate;
    private Priority priority;
    private String category;
    private TaskStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime completedAt;
    private String username;
    private boolean overdue;
    
    public TaskResponse(Long id, String title, String description, LocalDateTime dueDate, 
                       Priority priority, String category, TaskStatus status, 
                       LocalDateTime createdAt, LocalDateTime updatedAt, 
                       LocalDateTime completedAt, String username) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.priority = priority;
        this.category = category;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.completedAt = completedAt;
        this.username = username;
        this.overdue = status != TaskStatus.COMPLETED && dueDate.isBefore(LocalDateTime.now());
    }
}
