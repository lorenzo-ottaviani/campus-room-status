package fr.laplateforme.campus_room_status.dto;

import jakarta.validation.constraints.NotBlank;

public record BuildingSummaryDto(
        @NotBlank String id,
        @NotBlank String name
) {}
