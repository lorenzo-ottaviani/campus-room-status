package fr.laplateforme.campus_room_status.config;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "campus")
public record CampusProperties(
        @Valid @NotNull Api api,
        @Valid @NotNull Google google,
        @Valid @NotNull Cache cache,
        @Valid @NotNull Room room
) {

    public record Api(
            @NotBlank String version
    ) {}

    public record Google(
            @NotBlank String credentialsPath,
            @NotBlank @Email String delegatedAdminEmail,
            @NotBlank String customerId
    ) {}

    public record Cache (
            @Min(1) int buildingsRoomsTtlMinutes,
            @Min(1) int eventsTtlMinutes
    ) {}

    public record Room (
            @Min(1) int upcomingThresholdMinutes
    ) {}
}
