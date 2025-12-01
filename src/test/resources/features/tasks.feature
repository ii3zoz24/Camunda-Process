Feature: Tasks Service

  Scenario: Add a new task
    Given a new task with name "Test Task"
    When I add the task to the system
    Then the task should exist in the database

  Scenario: Assign tasks to users
    When I run the assignTasks service
    Then each task should be assigned to a user with max 5 tasks per user

  Scenario: Complete a task
    Given a task assigned to a user
    When I complete the task with status "COMPLETE"