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

    @ManyToMany
    @JoinTable(
            name = "task_assignees",
            joinColumns = @JoinColumn(name = "task_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id"))
    private Set<UserEntity> assignedUsers = new HashSet<>();

    @Column
    private LocalDateTime created_at;
}
