package se.jensen.elias.projectmanagementapp.task;

import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Component;
import se.jensen.elias.projectmanagementapp.project.ProjectEntity;
import se.jensen.elias.projectmanagementapp.project.ProjectRepository;
import se.jensen.elias.projectmanagementapp.task.dto.TaskRequestDTO;
import se.jensen.elias.projectmanagementapp.task.dto.TaskResponseDTO;

@Component
public class TaskMapper {

    private final ProjectRepository projectRepository;

    public TaskMapper(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public TaskResponseDTO mapToDTO(TaskEntity taskEntity) {
        return new TaskResponseDTO(
                taskEntity.getId(),
                taskEntity.getTitle(),
                taskEntity.getDescription(),
                taskEntity.getCreated_at()
        );
    }

    public TaskEntity mapToEntity(TaskRequestDTO taskRequestDTO) {
        ProjectEntity project = projectRepository.findById(taskRequestDTO.projectId())
                .orElseThrow(() -> new RuntimeException("Project not found"));
        return new TaskEntity(
                taskRequestDTO.title(),
                taskRequestDTO.description(),
                project
        );
    }
}
