package com.example.demo.delegate;

import com.example.demo.model.Task;
import com.example.demo.repository.TaskRepository;
import com.example.demo.service.TasksService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;


@Slf4j
@Component("ActivityAssigneeTaskToUsers")
@RequiredArgsConstructor
public class AssigneeTaskToUsersDelegate implements JavaDelegate {
    private final TaskRepository taskRepository;
    private final TasksService MytasksService;


        @Override
        @Transactional
        public void execute(DelegateExecution delegateTask) {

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




//                    taskRepository.flush();
//
//                    List<User> users = userRepository.findAll();
//
//                    if (users.isEmpty()) {
//                        log.info("No users found");
//                        return;
//                    }
//
//                    List<Task> priorityTasks = taskRepository.findByStatusOrderByIdAsc("ONHOLDING");
//                    List<Task> otherTasks = taskRepository.findByUserIsNullAndStatusNotOrderByIdAsc("ONHOLDING");
//                    priorityTasks.addAll(otherTasks);
//
//                    if (priorityTasks.isEmpty()) {
//                        log.info("No tasks to assign");
//                        return;
//                    }
//
//                    int index = 0;
//                    for (Task task : priorityTasks) {
//                        boolean assigned = false;
//                        int attempts = 0;
//
//                        while (!assigned && attempts < users.size()) {
//                            User user = users.get(index % users.size());
//                            int taskCount = taskRepository.countTasksByUserId(user.getId());
//                            if (taskCount < 5) {
//                                ProcessInstance instanceId = execution.getProcessEngineServices().getRuntimeService().startProcessInstanceByKey("Process");
//
//                                task.setUser(user);
//                                task.setInstanceId(instanceId.getId());
//                                task.setStatus("ASSIGNED");
//                                taskRepository.save(task);
//                                assigned = true;
//                                log.info("Assigned task '{}' to user '{}'", task.getName(), user.getUsername());
//                            }
//                            index++;
//                            attempts++;
//                        }
//
//                        if (!assigned) {
//                            if (!"ONHOLDING".equals(task.getStatus())) {
//                                task.setStatus("ONHOLDING");
//                                taskRepository.save(task);
//                            }
//                            log.warn("Task '{}' remains onHold", task.getName());
//                        }
//                    }
        }
    }

