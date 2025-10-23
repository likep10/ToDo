package kaz.example1.toDoApp.repositories;

import kaz.example1.toDoApp.model.TodoItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoItemRepository extends JpaRepository<TodoItem, Long> {
}
