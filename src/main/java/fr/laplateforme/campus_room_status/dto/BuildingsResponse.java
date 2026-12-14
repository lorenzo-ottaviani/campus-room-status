package fr.laplateforme.campus_room_status.dto;

import jakarta.validation.constraints.NotNull;

import java.time.Instant;
import java.util.List;

public record BuildingsResponse(
        @NotNull Instant timestamp,
        @NotNull List<BuildingDto> buildings
) {}
