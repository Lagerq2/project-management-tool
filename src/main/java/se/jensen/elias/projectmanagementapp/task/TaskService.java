package se.jensen.elias.projectmanagementapp.task;

import org.springframework.stereotype.Service;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public void createTask(TaskEntity task) {
        taskRepository.save(task);
    }
}
