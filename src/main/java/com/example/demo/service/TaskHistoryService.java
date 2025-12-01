package com.example.demo.service;

import com.example.demo.model.Task;
import com.example.demo.model.TaskHistory;
import com.example.demo.repository.TaskHistoryRepository;
import com.example.demo.repository.TaskRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
    public class TaskHistoryService {

        private final TaskRepository taskRepository;
        private final TaskHistoryRepository taskHistoryRepository;

        @Transactional
        public void moveTaskToHistory(Task task, String status) {
            TaskHistory history = new TaskHistory();
            history.setOriginalTaskId(task.getId());
            history.setName(task.getName());
            history.setUser(task.getUser());
            history.setOriginalTaskInstanceId(task.getInstanceId());
            history.setStatus(status);
            history.setCompletedAt(LocalDateTime.now());

            taskHistoryRepository.save(history);

            taskRepository.delete(task);
            taskRepository.flush();
        }
    }