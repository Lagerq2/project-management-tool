package se.jensen.elias.projectmanagementapp.project.dto;


import se.jensen.elias.projectmanagementapp.user.UserEntity;

import java.time.LocalDateTime;

public record ProjectRequestDTO(String title, String description, UserEntity owner_id, LocalDateTime created_at) {
}
