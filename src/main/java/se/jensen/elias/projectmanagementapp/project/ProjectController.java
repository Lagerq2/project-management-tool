package se.jensen.elias.projectmanagementapp.project;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.jensen.elias.projectmanagementapp.project.dto.ProjectRequestDTO;
import se.jensen.elias.projectmanagementapp.project.dto.ProjectResponseDTO;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<ProjectResponseDTO>> getAllProjects() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }

    @PostMapping("/create")
    public ResponseEntity<ProjectResponseDTO> createProject(@RequestBody ProjectRequestDTO projectRequestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.createProject(projectRequestDTO));
    }

    @GetMapping("/owned")
    public ResponseEntity<List<ProjectResponseDTO>> getOwnedProjects(Principal principal) {
        return ResponseEntity.ok(projectService.getOwnedProjects(principal.getName()));
    }

}
