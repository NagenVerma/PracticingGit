package com.ToDoApp.toDoApp.service;


import com.ToDoApp.toDoApp.entity.TodoEntity;
import com.ToDoApp.toDoApp.entity.UserEntity;
import com.ToDoApp.toDoApp.entity.TodoEntity;
import com.ToDoApp.toDoApp.entity.UserEntity;
import com.ToDoApp.toDoApp.repository.ToDoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ToDoService {
    @Autowired
    private ToDoRepository todoRepository;

    public TodoEntity addTask(TodoEntity todo) {
        return todoRepository.save(todo);
    }

    public List<TodoEntity> getTasks(UserEntity user) {
        return todoRepository.findByUser(user);
    }

    public void deleteTask(Long id) {
        todoRepository.deleteById(id);
    }
}
