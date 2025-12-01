package com.example.demo.bdd.stepdefs;

import com.example.demo.model.Task;
import com.example.demo.repository.TaskRepository;
import com.example.demo.service.TasksService;
import io.cucumber.java.en.*;
import lombok.RequiredArgsConstructor;
import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.runtime.ProcessInstance;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
public class TaskSteps {

    private final TasksService tasksService;
    private final TaskRepository taskRepository;
    private Task currentTask;
    private final RuntimeService runtimeService;

    @Given("a new task with name {string}")
    public void givenNewTask(String name) {
        currentTask = new Task();

        currentTask.setName(name);
        currentTask.setInstanceId("0");
    }

    @When("I add the task to the system")
    public void addTask() {
        currentTask = tasksService.addTask(currentTask);
    }

    @Then("the task should exist in the database")
    public void verifyTaskAdded() {
        assertNotNull(taskRepository.findById(currentTask.getId()));
    }


    @When("I run the assignTasks service")
    public void runAssignTasks() {
        tasksService.assignTasks();
    }

    @Then("each task should be assigned to a user with max 5 tasks per user")
    public void verifyTasksAssigned() {
        List<Task> tasks = taskRepository.findAll();
        for (Task task : tasks) {
            if (task.getStatus().equals("ASSIGNED")) {
                assertNotNull(task.getUser());
                assertTrue(taskRepository.countTasksByUserId(task.getUser().getId()) <= 5);
            }
        }
    }

    @Given("a task assigned to a user")
    public void taskAssigned() {
        currentTask = new Task();
        currentTask.setName("Task to complete");
        currentTask.setInstanceId("0");
        tasksService.addTask(currentTask);
        tasksService.assignTasks();
        currentTask = taskRepository.findById(currentTask.getId()).orElse(null);
    }

    @When("I complete the task with status {string}")
    public void completeTask(String status) {
        tasksService.CompletedTasks(currentTask.getInstanceId(), Map.of("status", status));
    }

}