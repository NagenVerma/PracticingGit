package com.ToDoApp.toDoApp.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "todos")  // table name in PostgreSQL
@Setter
@Getter
public class TodoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String title;

    private String description;

    private LocalDate date;
    private boolean completed = false;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;
}
