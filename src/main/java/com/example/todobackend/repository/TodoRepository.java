package com.example.todobackend.repository;

import com.example.todobackend.model.Todo;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TodoRepository extends MongoRepository<Todo, String> {
    
    // MongoRepository provides built-in methods:
    // - save(todo): Create or update
    // - findAll(): Get all todos
    // - findById(id): Get todo by id
    // - deleteById(id): Delete todo by id
    
    // Custom query methods (Spring Data will implement automatically)
    List<Todo> findByStatus(String status);
    
    List<Todo> findByOrderByCreatedOnDesc();
}