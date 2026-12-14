package fr.laplateforme.campus_room_status.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;
import java.util.List;
import java.util.Map;

public record RoomsResponse(
        @NotNull Instant timestamp,
        Map<String, Object> filters,
        @Min(0) int count,
        @NotNull List<RoomSummaryDto> rooms
) {}
