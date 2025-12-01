package com.codegnan.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.codegnan.model.Todo;
import com.codegnan.repository.TodoRepository;

@Service
public class TodoServiceImpl implements TodoService {

	private TodoRepository todoRepository;

	public TodoServiceImpl(TodoRepository todoRepository) {
		this.todoRepository = todoRepository;
	}

	@Override
	public List<Todo> getAllTodos() {
		return todoRepository.findAll();
	}

	@Override
	public Todo getTodoById(Long id) {
		return todoRepository.findById(id).orElseThrow(() -> new RuntimeException("Id not Found"));
	}

	@Override
	public Todo createTodo(Todo todo) {
		return todoRepository.save(todo);
	}

	@Override
	public Todo updateTo(Long id, Todo todo) {
		Todo existed=getTodoById(id);
		existed.setTitle(todo.getTitle());
		existed.setDescription(todo.getDescription());
		existed.setCompleted(todo.isCompleted());
		return todoRepository.save(existed);
	}

	@Override
	public void deleteTodo(Long id) {
		todoRepository.deleteById(id);
	}

	@Override
	public Todo toggleStatus(Long id) {
		Todo existed=getTodoById(id);
		existed.setCompleted(!existed.isCompleted());
		return todoRepository.save(existed);
	}

}