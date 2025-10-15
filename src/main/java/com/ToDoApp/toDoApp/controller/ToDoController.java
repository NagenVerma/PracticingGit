//package com.ToDoApp.toDoApp.controller;
//
//
//import com.ToDoApp.toDoApp.entity.TodoEntity;
//import com.ToDoApp.toDoApp.entity.UserEntity;
//import com.ToDoApp.toDoApp.service.ToDoService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/todos")
//public class ToDoController {
//
//    @Autowired
//    private ToDoService todoService;
//
//    @PostMapping
//    public TodoEntity addTask(@RequestBody TodoEntity todo) {
//        return todoService.addTask(todo);
//    }
//
//    @GetMapping
//    public List<TodoEntity> getTasks(@RequestBody UserEntity user) {
//        return todoService.getTasks(user);
//    }
//
//    @DeleteMapping("/{id}")
//    public String deleteTask(@PathVariable Long id) {
//        todoService.deleteTask(id);
//        return "Task deleted successfully";
//    }
//}
package com.ToDoApp.toDoApp.controller;

import com.ToDoApp.toDoApp.entity.TodoEntity;
import com.ToDoApp.toDoApp.entity.UserEntity;
import com.ToDoApp.toDoApp.repository.UserRepository;
import com.ToDoApp.toDoApp.service.ToDoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class ToDoController {

    @Autowired
    private ToDoService todoService;

    @Autowired
    private UserRepository userRepository;

    @PostMapping
    public TodoEntity addTask(@RequestBody TodoEntity todo) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        UserEntity user = userRepository.findByUsername(username).orElseThrow();
        todo.setUser(user);
        return todoService.addTask(todo);
    }

    @GetMapping
    public List<TodoEntity> getTasks() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        UserEntity user = userRepository.findByUsername(username).orElseThrow();
        return todoService.getTasks(user);
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id) {
        todoService.deleteTask(id);
        return "Task deleted successfully";
    }
}
