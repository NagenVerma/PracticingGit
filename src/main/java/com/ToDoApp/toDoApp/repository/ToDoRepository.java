package com.ToDoApp.toDoApp.repository;

import org.springframework.stereotype.Repository;
import com.ToDoApp.toDoApp.entity.TodoEntity;
import com.ToDoApp.toDoApp.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ToDoRepository extends JpaRepository<TodoEntity, Long> {
    List<TodoEntity> findByUser(UserEntity user);
}
