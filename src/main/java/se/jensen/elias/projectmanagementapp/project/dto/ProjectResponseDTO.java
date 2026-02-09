package se.jensen.elias.projectmanagementapp.project.dto;

import java.time.LocalDateTime;

public record ProjectResponseDTO(Long id, Long ownerId, String title, String description, LocalDateTime created_at) {
}
