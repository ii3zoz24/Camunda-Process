package com.example.demo.service;

import com.example.demo.model.Task;
import com.example.demo.model.User;
import com.example.demo.repository.TaskRepository;
import com.example.demo.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.TaskService;
import org.camunda.bpm.engine.runtime.ProcessInstance;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class TasksService {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final RuntimeService runtimeService;
    private final TaskService taskService;



    public Task addTask(Task task) {
        return taskRepository.save(task);
    }

    @Transactional
    public void softDeleteTask(String id) {
        Task task = taskRepository.findByInstanceId(id);
        task.setDeleted(true);
        taskRepository.save(task);
    }

    public void changeStatus(String id, String status) {
        Task task = taskRepository.findByInstanceId(id);
        task.setStatus(status);
        taskRepository.save(task);
    }

    @Transactional
    public void assignTasks() {

        List<Task> onHoldTasks = taskRepository.findByStatusOrderByIdAsc("ONHOLDING");
        List<Task> otherTasks = taskRepository.findByUserIsNullOrderByIdAsc();

        List<Task> tasksToAssign = new ArrayList<>();

        tasksToAssign.addAll(onHoldTasks);
        tasksToAssign.addAll(otherTasks);

        List<User> users = userRepository.findAll();


        int index = 0;

        for (Task task : tasksToAssign) {
            boolean assigned = false;
            int attempts = 0;

            while(!assigned && attempts < users.size()) {
                User user = users.get(index % users.size());
                int taskCount = taskRepository.countTasksByUserId(user.getId());

                if(taskCount < 5) {
                    Map<String, Object> vars =new HashMap<>();
                    vars.put("startedByAssign",true);
                    ProcessInstance instance = runtimeService.startProcessInstanceByKey("Process",vars);

                    task.setInstanceId(instance.getId());
                    task.setUser(user);
                    task.setStatus("ASSIGNED");
                    taskRepository.save(task);

                    assigned = true;
                    log.info("Assigned task '{}' to user '{}'", task.getName(), user.getUsername());
                }

                index++;
                attempts++;
            }

            if(!assigned) {
                task.setStatus("ONHOLDING");
                taskRepository.save(task);
                log.warn("Task '{}' remains onHold", task.getName());
            }
        }
    }


    public org.camunda.bpm.engine.task.Task findTaskByIdOrInstance(String id) {
        var task = taskService.createTaskQuery().taskId(id).singleResult();
        if (task != null) return task;

        return taskService.createTaskQuery()
                .processInstanceId(id)
                .active()
                .orderByTaskCreateTime()
                .asc()
                .list()
                .stream()
                .findFirst()
                .orElse(null);
    }

    public void CompletedTasks(String id, Map<String, String> body) {
        String status = body.getOrDefault("status", "").trim().toUpperCase();
        var task = findTaskByIdOrInstance(id);

        taskService.setVariable(task.getId(), "status", status);

        if (status.equalsIgnoreCase("COMPLETE") || status.equalsIgnoreCase("REJECT")) {
            taskService.complete(task.getId());
            changeStatus(id, status.toUpperCase());
            softDeleteTask(id);
        }
    }
}
