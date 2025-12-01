Camunda Task Manager

Camunda Task Manager is a smart task management system built using Camunda BPM. It distributes tasks evenly among users, ensuring that no user has more than 5 tasks at a time. A scheduler runs every 10 minutes to trigger the Camunda process automatically. When a task is completed, its status is updated and it is soft-deleted; similarly, if a task is rejected, its status is updated and it is removed.

Features

- Balanced task distribution among users
- Maximum of 5 tasks per user
- Automatic Camunda process trigger every 10 minutes
- Task lifecycle management with status updates
- Soft deletion of completed or rejected tasks

How It Works

1. The scheduler triggers the Camunda process every 10 minutes.
2. Tasks are distributed evenly to users.
3. Users complete or reject tasks.
4. Task status is updated and tasks are soft-deleted accordingly.

This setup ensures efficient task tracking and balanced workload across the team.
