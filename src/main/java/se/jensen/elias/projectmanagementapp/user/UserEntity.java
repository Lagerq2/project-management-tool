package se.jensen.elias.projectmanagementapp.user;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import se.jensen.elias.projectmanagementapp.project.ProjectEntity;
import se.jensen.elias.projectmanagementapp.task.TaskEntity;

import java.util.Set;


@Entity
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @NotNull
    @Column
    private String username;
    @NotNull
    @Column
    private String password;
    @NotNull
    @Column
    private String email;

    @OneToMany(mappedBy = "owner")
    private Set<ProjectEntity> ownedProjects;

    @ManyToMany(mappedBy = "assignedUsers")
    private Set<TaskEntity> assignedTasks;

    public UserEntity(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }

    public UserEntity() {
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Set<ProjectEntity> getOwnedProjects() {
        return ownedProjects;
    }

    public void setOwnedProjects(Set<ProjectEntity> ownedProjects) {
        this.ownedProjects = ownedProjects;
    }

    public Set<TaskEntity> getAssignedTasks() {
        return assignedTasks;
    }

    public void setAssignedTasks(Set<TaskEntity> assignedTasks) {
        this.assignedTasks = assignedTasks;
    }

}
