package fr.laplateforme.campus_room_status.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record BuildingDto(
        @NotBlank String id,
        @NotBlank String name,
        String address,
        @Min(1) int floors
) {}
