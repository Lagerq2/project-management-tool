package se.jensen.elias.projectmanagementapp.dashboard;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import se.jensen.elias.projectmanagementapp.project.ProjectService;
import se.jensen.elias.projectmanagementapp.project.dto.ProjectResponseDTO;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {
    private final ProjectService projectService;

    public DashboardController(ProjectService projectService) {
        this.projectService = projectService;
    }

    public ResponseEntity<ProjectResponseDTO> getProjects() {
        return null;
    }
}
