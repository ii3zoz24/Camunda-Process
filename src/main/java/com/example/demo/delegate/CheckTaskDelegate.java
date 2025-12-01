package com.example.demo.delegate;

import com.example.demo.model.User;
import com.example.demo.repository.TaskRepository;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

import static com.example.demo.controller.RoleController.user;

@Slf4j
@Component("checkTaskDelegate")
@RequiredArgsConstructor
public class CheckTaskDelegate implements JavaDelegate {

    private final UserRepository userRepository;
    private final TaskRepository taskRepository;

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        List<User> users = userRepository.findAll();

        List<User> availableUsers = users.stream()
                .filter(u -> taskRepository.countTasksByUserId(u.getId()) < 5)
                .collect(Collectors.toList());

        execution.setVariable("users", availableUsers);
        execution.setVariable("isFull", availableUsers.isEmpty());

        log.info("Available users: {}, isFull: {}", availableUsers.size(), availableUsers.isEmpty());
    }
}