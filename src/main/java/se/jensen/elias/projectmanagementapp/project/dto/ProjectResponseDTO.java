package se.jensen.elias.projectmanagementapp.project.dto;

import java.time.LocalDateTime;

public record ProjectResponseDTO(Long id, String title, String description, LocalDateTime created_at) {
}
