package com.example.demo.controller;

import com.example.demo.model.Task;
import com.example.demo.service.TasksService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class TaskController {

    private final TasksService tasksService;

        @PostMapping("/addTasks")
        public Task add(@RequestBody Task task) {
            return tasksService.addTask(task);
        }


    }

