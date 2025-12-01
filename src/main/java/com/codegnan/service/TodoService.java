package com.codegnan.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.codegnan.model.Todo;

@Service
public interface TodoService {
	List<Todo> getAllTodos();

	Todo getTodoById(Long id);

	Todo createTodo(Todo todo);

	Todo updateTo(Long id, Todo todo);
	
	void deleteTodo(Long id);
	
	Todo toggleStatus(Long id);
}
