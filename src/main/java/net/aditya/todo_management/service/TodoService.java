package net.aditya.todo_management.service;
import java.util.List;

import net.aditya.todo_management.dto.TodoDto;
import net.aditya.todo_management.entity.Todo;

public interface TodoService {
    TodoDto addTodo(TodoDto todoDto);
    TodoDto getTodoById(Long id);
    List<TodoDto> getAllTodos();
    TodoDto updateTodo(Long id, TodoDto todoDto);
    void deleteTodoById(Long id);
    TodoDto completeTodo(Long id);
    TodoDto uncompleteTodo(Long id);
}
