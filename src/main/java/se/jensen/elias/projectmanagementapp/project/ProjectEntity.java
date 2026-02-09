package se.jensen.elias.projectmanagementapp.project;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import se.jensen.elias.projectmanagementapp.task.TaskEntity;
import se.jensen.elias.projectmanagementapp.user.UserEntity;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Entity
public class ProjectEntity {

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
    @JoinColumn(name = "owner_id")
    private UserEntity owner;

    @OneToMany(mappedBy = "project",  cascade = CascadeType.ALL,  orphanRemoval = true)
    private Set<TaskEntity> task;

    @Column
    private LocalDateTime created_at;

    public ProjectEntity() {
    }

    public ProjectEntity(String title, String description, UserEntity owner) {
        this.title = title;
        this.description = description;
        this.owner = owner;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public UserEntity getOwner() {
        return owner;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setOwner_id(UserEntity owner) {
        this.owner = owner;
    }

    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }

}
