package com.example.demo.todo;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TodoService {
	private final Map<Long, Todo> idToTodo = new ConcurrentHashMap<>();
	private final AtomicLong idGenerator = new AtomicLong(1);

	public List<Todo> listTodos() {
		return Collections.unmodifiableList(new ArrayList<>(idToTodo.values()));
	}

	public Optional<Todo> getTodo(long id) {
		return Optional.ofNullable(idToTodo.get(id));
	}

	public Todo createTodo(Todo toCreate) {
		long id = idGenerator.getAndIncrement();
		Todo created = new Todo(id, toCreate.getTitle(), toCreate.isCompleted());
		idToTodo.put(id, created);
		return created;
	}

	public Optional<Todo> updateTodo(long id, Todo toUpdate) {
		if (!idToTodo.containsKey(id)) {
			return Optional.empty();
		}
		Todo updated = new Todo(id, toUpdate.getTitle(), toUpdate.isCompleted());
		idToTodo.put(id, updated);
		return Optional.of(updated);
	}

	public boolean deleteTodo(long id) {
		return idToTodo.remove(id) != null;
	}
}