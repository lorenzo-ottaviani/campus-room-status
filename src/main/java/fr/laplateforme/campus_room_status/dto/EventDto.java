package fr.laplateforme.campus_room_status.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

public record EventDto(
        @NotBlank String title,
        @NotNull Instant start,
        @NotNull Instant end,
        @NotBlank String organizer
) {}
