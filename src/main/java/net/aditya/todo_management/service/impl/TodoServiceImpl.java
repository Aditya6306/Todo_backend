package net.aditya.todo_management.service.impl;

import net.aditya.todo_management.service.TodoService;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.annotation.JsonCreator.Mode;

import net.aditya.todo_management.dto.TodoDto;
import net.aditya.todo_management.entity.Todo;
import net.aditya.todo_management.exception.ResourceNotFoundException;
import net.aditya.todo_management.repository.TodoRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import java.util.List;
import java.util.ArrayList;

@Service
@AllArgsConstructor
public class TodoServiceImpl implements TodoService {

    private ModelMapper modelMapper;
    TodoRepository todoRepository;
    @Override
    public TodoDto addTodo(TodoDto todoDto) {
      
        Todo todo =    modelMapper.map(todoDto, Todo.class);

        Todo savedTodo = todoRepository.save(todo);
        
        TodoDto savedTodoDto = modelMapper.map(savedTodo, TodoDto.class);

        return savedTodoDto;
    }

    @Override
    public TodoDto getTodoById(Long id) {
        Todo todo = todoRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Todo not found with id: " + id));
        return modelMapper.map(todo, TodoDto.class);
    }

    @Override
    public List<TodoDto> getAllTodos() {
        List<Todo> todos = todoRepository.findAll();
        List<TodoDto> todoDtos = new ArrayList<>();
        for (Todo todo : todos) {
            todoDtos.add(modelMapper.map(todo, TodoDto.class));
        }
        return todoDtos;
    }

    @Override
    public TodoDto updateTodo(Long id, TodoDto todoDto) {
        Todo existingTodo = todoRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Todo not found with id: " + id));
        
        existingTodo.setTitle(todoDto.getTitle());
        existingTodo.setDescription(todoDto.getDescription());
        existingTodo.setCompleted(todoDto.isCompleted());
        
        Todo updatedTodo = todoRepository.save(existingTodo);
        
        return modelMapper.map(updatedTodo, TodoDto.class);
    }

    @Override
    public void deleteTodoById(Long id) {
        Todo existingTodo = todoRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Todo not found with id: " + id));
        todoRepository.delete(existingTodo);
    }

    @Override
    public TodoDto completeTodo(Long id) {
        Todo existingTodo = todoRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Todo not found with id: " + id));
        existingTodo.setCompleted(Boolean.TRUE);
        Todo completedTodo = todoRepository.save(existingTodo);
        return modelMapper.map(completedTodo, TodoDto.class);
    }

    @Override
    public TodoDto uncompleteTodo(Long id) {
        Todo existingTodo = todoRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Todo not found with id: " + id));
        existingTodo.setCompleted(Boolean.FALSE);
        Todo uncompletedTodo = todoRepository.save(existingTodo);
        return modelMapper.map(uncompletedTodo, TodoDto.class);
    }
}




// https://whatsapp.com/channel/0029VaCrf7VHFxP80VXkkQ1F