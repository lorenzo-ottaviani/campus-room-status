package fr.laplateforme.campus_room_status.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record PeriodDto(
        @NotNull LocalDate start,
        @NotNull LocalDate end
) {}
