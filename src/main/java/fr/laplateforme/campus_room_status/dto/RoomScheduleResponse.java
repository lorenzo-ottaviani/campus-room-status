package fr.laplateforme.campus_room_status.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record RoomScheduleResponse(
        @NotBlank @JsonProperty("room_code") String roomCode,
        @NotNull PeriodDto period,
        @NotNull List<EventDto> events
) {}
