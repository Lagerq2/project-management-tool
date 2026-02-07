package se.jensen.elias.projectmanagementapp.project;

import org.springframework.stereotype.Component;
import se.jensen.elias.projectmanagementapp.project.dto.ProjectRequestDTO;
import se.jensen.elias.projectmanagementapp.project.dto.ProjectResponseDTO;

@Component
public class ProjectMapper {

    public ProjectResponseDTO mapToDto(ProjectEntity projectModel) {
        return new ProjectResponseDTO(
                projectModel.getId(),
                projectModel.getTitle(),
                projectModel.getDescription(),
                projectModel.getCreated_at()
        );
    }

    public ProjectEntity mapToModel(ProjectRequestDTO projectRequestDTO) {
        return new ProjectEntity(
                projectRequestDTO.title(),
                projectRequestDTO.description(),
                projectRequestDTO.owner_id(),
                projectRequestDTO.created_at()
        );
    }
}
