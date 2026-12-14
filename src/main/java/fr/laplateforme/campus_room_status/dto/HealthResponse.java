package fr.laplateforme.campus_room_status.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

public record HealthResponse(
        @NotBlank String status,
        @NotBlank String version,
        @JsonProperty("google_admin_api_connected") boolean googleAdminApiConnected,
        @JsonProperty("google_calendar_api_connected") boolean googleCalendarApiConnected,
        @JsonProperty("last_sync") Instant lastSync,
        @Min(0) @JsonProperty("response_time_ms") long responseTimeMs
) {}
