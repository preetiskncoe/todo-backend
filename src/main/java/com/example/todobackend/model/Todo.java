package com.example.todobackend.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "todos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Todo {
    
    @Id
    private String id;
    
    private String title;
    
    private String description;
    
    private LocalDateTime createdOn; // time stamp
    
    private LocalDateTime modifiedOn; // time stamp
    
    private String status; // "PENDING" or "COMPLETED"

    public Todo(String title, String description, LocalDateTime createdOn, 
                LocalDateTime modifiedOn, String status) {
        this.title = title;
        this.description = description;
        this.createdOn = createdOn;
        this.modifiedOn = modifiedOn;
        this.status = status;
    }
}