package fr.laplateforme.campus_room_status.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

public record ErrorResponse(
        @NotNull ErrorDetail error
) {

    public record ErrorDetail(
            @NotBlank String code,
            @NotBlank String message,
            @NotNull Instant timestamp

    ) {}
}
