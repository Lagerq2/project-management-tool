package se.jensen.elias.projectmanagementapp.task;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.jensen.elias.projectmanagementapp.task.dto.TaskRequestDTO;
import se.jensen.elias.projectmanagementapp.task.dto.TaskResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/create")
    public ResponseEntity createTask(@RequestBody TaskRequestDTO task) {
        return ResponseEntity.ok().body( taskService.createTask(task));
    }

    @GetMapping("/all")
    public ResponseEntity<List<TaskResponseDTO>> getAllTasks() {
        return ResponseEntity.ok().body(taskService.getAllTasks());
    }
}
