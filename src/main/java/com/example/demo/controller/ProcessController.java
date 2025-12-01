package com.example.demo.controller;

import com.example.demo.delegate.ProcessStarter;
import com.example.demo.repository.TaskRepository;
import com.example.demo.service.TaskHistoryService;
import com.example.demo.service.TasksService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/process")
@RequiredArgsConstructor
public class ProcessController {

    private final RuntimeService runtimeService;
    private final ProcessStarter processStarter;
    private final TaskService taskService;
    private final TaskRepository taskRepository;
    private final TasksService MytasksService;
    private final TaskHistoryService taskHistoryService;

    @PostMapping("/start")
    public ResponseEntity<String> start() {
        runtimeService.startProcessInstanceById(processStarter.getProcessDefinitionId("Process"));
        return ResponseEntity.ok("Process started");
    }


    @Transactional
    @PostMapping("/{id}/complete")
    public void completeTask(
            @PathVariable String id,
            @RequestBody Map<String, String> body
    ) {
        MytasksService.CompletedTasks(id, body);
    }
}