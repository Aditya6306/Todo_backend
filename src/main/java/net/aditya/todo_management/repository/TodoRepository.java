package net.aditya.todo_management.repository;
import net.aditya.todo_management.entity.Todo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, Long> {
    
}
