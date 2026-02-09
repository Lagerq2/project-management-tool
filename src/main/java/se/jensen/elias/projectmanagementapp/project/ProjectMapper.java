package se.jensen.elias.projectmanagementapp.project;

import org.springframework.stereotype.Component;
import se.jensen.elias.projectmanagementapp.project.dto.ProjectRequestDTO;
import se.jensen.elias.projectmanagementapp.project.dto.ProjectResponseDTO;
import se.jensen.elias.projectmanagementapp.user.UserEntity;
import se.jensen.elias.projectmanagementapp.user.UserRepository;

@Component
public class ProjectMapper {

    private final UserRepository userRepository;

    public ProjectMapper(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public ProjectResponseDTO mapToDto(ProjectEntity projectModel) {
        return new ProjectResponseDTO(
                projectModel.getId(),
                projectModel.getOwner().getId(),
                projectModel.getTitle(),
                projectModel.getDescription(),
                projectModel.getCreated_at()
        );
    }

    public ProjectEntity mapToModel(ProjectRequestDTO projectRequestDTO) {
        UserEntity userEntity = userRepository.findById(projectRequestDTO.ownerId())
                .orElseThrow(()-> new RuntimeException("User not found"));

        return new ProjectEntity(
                projectRequestDTO.title(),
                projectRequestDTO.description(),
                userEntity
        );
    }
}
