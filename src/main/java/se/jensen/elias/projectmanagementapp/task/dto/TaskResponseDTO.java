package se.jensen.elias.projectmanagementapp.task.dto;

import java.time.LocalDateTime;

public record TaskResponseDTO(Long id, String title, String description, LocalDateTime created_at) {
}
