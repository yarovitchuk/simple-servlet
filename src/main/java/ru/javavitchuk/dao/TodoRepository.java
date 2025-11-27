package ru.javavitchuk.dao;

import ru.javavitchuk.model.Todo;

import java.util.HashMap;
import java.util.Map;

public class TodoRepository {

    private final Map<Integer, Todo> map = new HashMap<>() {{
        put(1, new Todo(1, "Some description"));
    }};
    private Integer counter = 0;

    public Todo get(Integer id) {
        return map.get(id);
    }

    public Todo save(Todo todo) {
        if (map.containsKey(todo.getId())) {
            map.put(todo.getId(), todo);
        }

        todo.setId(counter++);
        map.put(todo.getId(), todo);

        return todo;
    }
}
