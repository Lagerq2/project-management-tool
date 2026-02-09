package se.jensen.elias.projectmanagementapp.task.dto;

import java.io.Serializable;
import java.time.LocalDateTime;

public record TaskRequestDTO(String title, String description, Long projectId) {
}
