package ru.javavitchuk.service;

import ru.javavitchuk.dao.TodoRepository;
import ru.javavitchuk.model.Todo;

public class TodoService {

    public static final String NAME = "todoService";

    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public Todo create(Todo todo) {
        return this.todoRepository.save(todo);
    }

    public Todo update(Todo todo) {
        return this.todoRepository.save(todo);
    }

    public Todo get(Integer id) {
        return this.todoRepository.get(id);
    }
}
