package com.example.demo.listener;

import com.example.demo.model.Task;
import com.example.demo.repository.TaskRepository;
import com.example.demo.service.TasksService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateTask;
import org.camunda.bpm.engine.delegate.TaskListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component("assignTasksListener")
@RequiredArgsConstructor
public class AssignTasksListener implements TaskListener {

    private final TaskRepository taskRepository;
    private final TasksService MytasksService;

    @Override
    @Transactional
    public void notify(DelegateTask delegateTask) {
        Boolean startedByAssign = (Boolean) delegateTask.getVariable("startedByAssign");

        if (Boolean.TRUE.equals(startedByAssign)){
            log.info("Skipping assignTasks because startedByAssign = true");
            return;
        }

        Task task = taskRepository.findByInstanceId(delegateTask.getProcessInstanceId());
        MytasksService.assignTasks();
        if(task != null) {
            log.info("Task '{}' is being executed. Current status: {}", task.getName(), task.getStatus());
        }
    }
}








/*
import java.util.List;
@Slf4j
@Component("assignTasksListener")
@RequiredArgsConstructor
public class AssignTasksListener implements TaskListener {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TaskRepository taskRepository;

    @Override
    public void notify(DelegateTask delegateTask) {

        List<User> users = userRepository.findAll();
        List<Task> unassignedTasks = taskRepository.findByUserIsNullOrderByIdAsc();

        if (users.isEmpty() || unassignedTasks.isEmpty()) {
            log.info("No users or no unassigned tasks found");
            return;
        }

        int index = 0;
        for (Task task : unassignedTasks) {
            boolean assigned = false;
            int attempts = 0;

            while (!assigned && attempts < users.size()) {
                User user = users.get(index % users.size());
                int taskCount =  taskRepository.countTasksByUserId(user.getId());
                if (taskCount < 5) {
                    ProcessInstance instanceId = delegateTask.getProcessEngineServices().getRuntimeService().startProcessInstanceByKey("Process");
                    task.setUser(user);
                    task.setInstanceId(instanceId.getId());
                    task.setStatus("assigned");
                    taskRepository.save(task);
                    assigned = true;
                    log.info("Assigned task '{}' to user '{}'", task.getName(), user.getUsername());
                }
                index++;
                attempts++;
            }

            if (!assigned) {
                task.setStatus("onHolding");
                log.warn("All users have 5 or more tasks. Task '{}' remains unassigned", task.getName());
            }
        }
    }
}*/