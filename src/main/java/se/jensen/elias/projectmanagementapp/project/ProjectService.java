package se.jensen.elias.projectmanagementapp.project;

import org.springframework.stereotype.Service;
import se.jensen.elias.projectmanagementapp.project.dto.ProjectRequestDTO;
import se.jensen.elias.projectmanagementapp.project.dto.ProjectResponseDTO;
import se.jensen.elias.projectmanagementapp.user.UserEntity;
import se.jensen.elias.projectmanagementapp.user.UserRepository;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final ProjectMapper projectMapper;

    public ProjectService(ProjectRepository projectRepository, UserRepository userRepository, ProjectMapper projectMapper) {
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
        this.projectMapper = projectMapper;
    }

    public List<ProjectResponseDTO> getAllProjects() {
        return projectRepository.findAll()
                .stream()
                .map(projectMapper::mapToDto)
                .toList();
    }

    public ProjectResponseDTO createProject(ProjectRequestDTO projectRequestDTO) {
        return projectMapper.mapToDto(projectRepository.save(projectMapper.mapToModel(projectRequestDTO)));
    }

    public List<ProjectResponseDTO> getOwnedProjects(String username) {
        UserEntity user = userRepository.findByUsername(username);
        if (user == null) {
            throw new RuntimeException("User not found");
        }


        return projectRepository.findByOwner_Id(user.getId())
                .stream()
                .map(projectMapper::mapToDto)
                .toList();
    }
}
