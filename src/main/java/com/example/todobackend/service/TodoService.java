package com.example.todobackend.service;

import com.example.todobackend.model.Todo;
import com.example.todobackend.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TodoService {
    
    @Autowired
    private TodoRepository todoRepository;
    
    // Get all todos
    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }
    
    // Get todo by id
    public Optional<Todo> getTodoById(String id) {
        return todoRepository.findById(id);
    }
    
    // Create new todo
    public Todo createTodo(Todo todo) {
        // Set timestamps
        LocalDateTime now = LocalDateTime.now();
        todo.setCreatedOn(now);
        todo.setModifiedOn(now);
        
        // Set default status if not provided
        if (todo.getStatus() == null || todo.getStatus().isEmpty()) {
            todo.setStatus("PENDING");
        }
        
        return todoRepository.save(todo);
    }
    
    // Update existing todo
    public Todo updateTodo(String id, Todo updatedTodo) {
        Optional<Todo> existingTodo = todoRepository.findById(id);
        
        if (existingTodo.isPresent()) {
            Todo todo = existingTodo.get();
            
            // Update fields
            todo.setTitle(updatedTodo.getTitle());
            todo.setDescription(updatedTodo.getDescription());
            todo.setStatus(updatedTodo.getStatus());
            
            // Update modified timestamp
            todo.setModifiedOn(LocalDateTime.now());
            
            // Keep the original createdOn timestamp
            
            return todoRepository.save(todo);
        } else {
            throw new RuntimeException("Todo not found with id: " + id);
        }
    }
    
    // Mark todo as completed
    public Todo markAsCompleted(String id) {
        Optional<Todo> existingTodo = todoRepository.findById(id);
        
        if (existingTodo.isPresent()) {
            Todo todo = existingTodo.get();
            todo.setStatus("COMPLETED");
            todo.setModifiedOn(LocalDateTime.now());
            return todoRepository.save(todo);
        } else {
            throw new RuntimeException("Todo not found with id: " + id);
        }
    }
    
    // Delete todo
    public void deleteTodo(String id) {
        if (todoRepository.existsById(id)) {
            todoRepository.deleteById(id);
        } else {
            throw new RuntimeException("Todo not found with id: " + id);
        }
    }
    
    // Get todos by status
    public List<Todo> getTodosByStatus(String status) {
        return todoRepository.findByStatus(status);
    }
}