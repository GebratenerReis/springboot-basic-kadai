package com.example.springkadaitodo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.springkadaitodo.entity.ToDo;
import com.example.springkadaitodo.repository.ToDoRepository;

@Service
public class ToDoService {

    private final ToDoRepository toDoRepository;

    // コンストラクタインジェクション（DI）
    public ToDoService(ToDoRepository toDoRepository) {
        this.toDoRepository = toDoRepository;
    }

    // すべてのToDoを取得する
    public List<ToDo> getAllToDos() {
        return toDoRepository.findAll();
    }
}