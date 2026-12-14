package fr.laplateforme.campus_room_status.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import fr.laplateforme.campus_room_status.model.RoomStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record RoomDetailDto(
        @NotBlank String code,
        @NotBlank String name,
        @NotNull BuildingSummaryDto building,
        int floor,
        @Min(0) int capacity,
        String type,
        @NotNull RoomStatus status,
        @JsonProperty("current_event") EventDto currentEvent,
        @JsonProperty("next_event") EventDto nextEvent,
        @NotNull @JsonProperty("schedule_today") List<EventDto> scheduleToday
) {}
