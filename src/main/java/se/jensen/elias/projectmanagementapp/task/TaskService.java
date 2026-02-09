package se.jensen.elias.projectmanagementapp.task;

import org.springframework.stereotype.Service;
import se.jensen.elias.projectmanagementapp.task.dto.TaskRequestDTO;
import se.jensen.elias.projectmanagementapp.task.dto.TaskResponseDTO;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;

    public TaskService(TaskRepository taskRepository,  TaskMapper taskMapper) {
        this.taskRepository = taskRepository;
        this.taskMapper = taskMapper;
    }

    public TaskResponseDTO createTask(TaskRequestDTO task) {
        return taskMapper.mapToDTO(taskRepository.save(taskMapper.mapToEntity(task)));
    }

    public List<TaskResponseDTO> getAllTasks() {
       return taskRepository.findAll()
                .stream()
                .map(taskMapper::mapToDTO)
                .toList();
    }
}
