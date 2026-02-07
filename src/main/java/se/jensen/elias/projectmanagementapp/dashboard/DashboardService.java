package se.jensen.elias.projectmanagementapp.dashboard;

import org.springframework.stereotype.Service;
import se.jensen.elias.projectmanagementapp.project.ProjectService;
import se.jensen.elias.projectmanagementapp.project.dto.ProjectResponseDTO;

@Service
public class DashboardService {
    ProjectService projectService;

    public DashboardService(ProjectService projectService) {
        this.projectService = projectService;
    }

    public ProjectResponseDTO getOwnedProjects() {
        return null;
    }
}
