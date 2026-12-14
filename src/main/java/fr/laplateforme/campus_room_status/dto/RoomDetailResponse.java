package fr.laplateforme.campus_room_status.dto;

import jakarta.validation.constraints.NotNull;

import java.time.Instant;

public record RoomDetailResponse(
        @NotNull Instant timestamp,
        @NotNull RoomDetailDto room
) {}
