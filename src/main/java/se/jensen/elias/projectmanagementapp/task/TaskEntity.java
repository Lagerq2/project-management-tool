package se.jensen.elias.projectmanagementapp.task;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import se.jensen.elias.projectmanagementapp.project.ProjectEntity;
import se.jensen.elias.projectmanagementapp.user.UserEntity;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
public class TaskEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotNull
    @Column
    private String title;

    @NotNull
    @Column
    private String description;

    @ManyToOne
    @JoinColumn(name = "project_id")
    private ProjectEntity project;


    @Column
    private LocalDateTime created_at;

    public TaskEntity() {}

    public TaskEntity(String title, String description,  ProjectEntity project) {
        this.title = title;
        this.description = description;
        this.project = project;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public ProjectEntity getProject() {
        return project;
    }
    public void setProject(ProjectEntity project) {
        this.project = project;
    }
    public LocalDateTime getCreated_at() {
        return created_at;
    }
    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }
}

