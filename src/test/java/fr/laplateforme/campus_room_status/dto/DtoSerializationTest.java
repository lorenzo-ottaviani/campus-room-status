package fr.laplateforme.campus_room_status.dto;

import fr.laplateforme.campus_room_status.model.RoomStatus;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

public class DtoSerializationTest {

    private final ObjectMapper objectMapper = JsonMapper.builder().build();

    @Test
    void shouldSerializeBuildingsResponse() {
        BuildingDto building = new BuildingDto(
                "T-001",
                "Tour Caesar",
                "5 Avenue des Jonquilles, 13015 MARSEILLE",
                2
        );
        BuildingsResponse response = new BuildingsResponse(
                Instant.parse("2026-11-30T14:30:00Z"),
                List.of(building)
        );

        String json = objectMapper.writeValueAsString(response);
        JsonNode root = objectMapper.readTree(json);
        JsonNode firstBuilding = root.get("buildings").get(0);

        assertAll("BuildingsResponse JSON verification",
                () -> assertThat(root.get("timestamp").asString()).isEqualTo("2026-11-30T14:30:00Z"),
                () -> assertThat(root.get("buildings").isArray()).isTrue(),
                () -> assertThat(root.get("buildings").size()).isEqualTo(1),
                () -> assertThat(firstBuilding.get("id").asString()).isEqualTo("T-001"),
                () -> assertThat(firstBuilding.get("name").asString()).isEqualTo("Tour Caesar"),
                () -> assertThat(firstBuilding.get("address").asString())
                        .isEqualTo("5 Avenue des Jonquilles, 13015 MARSEILLE"),
                () -> assertThat(firstBuilding.get("floors").asInt()).isEqualTo(2)
        );
    }

    @Test
    void shouldSerializeRoomsResponse() {
        RoomSummaryDto room = new RoomSummaryDto(
                "R-104",
                "Gattus Major",
                new BuildingSummaryDto("T-001", "Tour Caesar"),
                1,
                25,
                "class room",
                RoomStatus.AVAILABLE,
                null,
                new EventDto("English Class", Instant.parse("2026-11-30T15:00:00Z"),
                        Instant.parse("2026-11-30T16:00:00Z"), "Ines Teacher")
        );
        RoomsResponse response = new RoomsResponse(
                Instant.parse("2026-11-30T14:30:00Z"),
                Map.of(
                        "building", "T-001",
                        "status", "available",
                        "capacity_min", 20
                ),
                1,
                List.of(room)
        );

        String json = objectMapper.writeValueAsString(response);
        JsonNode root = objectMapper.readTree(json);
        JsonNode firstRoom = root.get("rooms").get(0);

        assertAll("RoomResponse JSON verification",
                () -> assertThat(root.get("timestamp").asString()).isEqualTo("2026-11-30T14:30:00Z"),
                () -> assertThat(root.get("filters").isObject()).isTrue(),
                () -> assertThat(root.get("count").asInt()).isEqualTo(1),
                () -> assertThat(root.get("rooms").isArray()).isTrue(),
                () -> assertThat(root.get("rooms").size()).isEqualTo(1),
                () -> assertThat(firstRoom.get("code").asString()).isEqualTo("R-104"),
                () -> assertThat(firstRoom.get("name").asString()).isEqualTo("Gattus Major"),
                () -> assertThat(firstRoom.get("building").get("id").asString()).isEqualTo("T-001"),
                () -> assertThat(firstRoom.get("building").get("name").asString()).isEqualTo("Tour Caesar"),
                () -> assertThat(firstRoom.get("floor").asInt()).isEqualTo(1),
                () -> assertThat(firstRoom.get("capacity").asInt()).isEqualTo(25),
                () -> assertThat(firstRoom.get("type").asString()).isEqualTo("class room"),
                () -> assertThat(firstRoom.get("status").asString()).isEqualTo("available"),
                () -> assertThat(firstRoom.has("current_event")).isTrue(),
                () -> assertThat(firstRoom.get("current_event").isNull()).isTrue(),
                () -> assertThat(firstRoom.get("next_event").get("title").asString())
                        .isEqualTo("English Class"),
                () -> assertThat(firstRoom.get("next_event").get("start").asString())
                        .isEqualTo("2026-11-30T15:00:00Z"),
                () -> assertThat(firstRoom.get("next_event").get("end").asString())
                        .isEqualTo("2026-11-30T16:00:00Z"),
                () -> assertThat(firstRoom.get("next_event").get("organizer").asString())
                        .isEqualTo("Ines Teacher")
        );
    }

    @Test
    void shouldSerializeRoomDetailResponse() {
        EventDto englishClass = new EventDto(
                "English Class",
                Instant.parse("2026-11-30T15:00:00Z"),
                Instant.parse("2026-11-30T16:00:00Z"),
                "Ines Teacher"
        );
        EventDto mathematicsClass = new EventDto(
                "Mathematics Class",
                Instant.parse("2026-11-30T08:00:00Z"),
                Instant.parse("2026-11-30T10:00:00Z"),
                "Crazy Teacher"
        );
        EventDto hardwareClass = new EventDto(
                "Hardware Class",
                Instant.parse("2026-11-30T11:00:00Z"),
                Instant.parse("2026-11-30T12:00:00Z"),
                "Crazy Teacher"
        );
        RoomDetailDto room = new RoomDetailDto(
                "R-104",
                "Gattus Major",
                new BuildingSummaryDto("T-001", "Tour Caesar"),
                1,
                25,
                "class room",
                RoomStatus.AVAILABLE,
                null,
                englishClass,
                List.of(mathematicsClass, hardwareClass, englishClass)
        );
        RoomDetailResponse response = new RoomDetailResponse(
                Instant.parse("2026-11-30T14:30:00Z"),
                room
        );

        String json = objectMapper.writeValueAsString(response);
        JsonNode root = objectMapper.readTree(json);
        JsonNode firstRoom = root.get("room");

        assertAll("RoomDetailResponse JSON verification",
                () -> assertThat(root.get("timestamp").asString()).isEqualTo("2026-11-30T14:30:00Z"),
                () -> assertThat(root.get("room").isObject()).isTrue(),
                () -> assertThat(firstRoom.get("code").asString()).isEqualTo("R-104"),
                () -> assertThat(firstRoom.get("name").asString()).isEqualTo("Gattus Major"),
                () -> assertThat(firstRoom.get("building").get("id").asString()).isEqualTo("T-001"),
                () -> assertThat(firstRoom.get("building").get("name").asString()).isEqualTo("Tour Caesar"),
                () -> assertThat(firstRoom.get("floor").asInt()).isEqualTo(1),
                () -> assertThat(firstRoom.get("capacity").asInt()).isEqualTo(25),
                () -> assertThat(firstRoom.get("type").asString()).isEqualTo("class room"),
                () -> assertThat(firstRoom.get("status").asString()).isEqualTo("available"),
                () -> assertThat(firstRoom.has("current_event")).isTrue(),
                () -> assertThat(firstRoom.get("current_event").isNull()).isTrue(),
                () -> assertThat(firstRoom.get("next_event").get("title").asString())
                        .isEqualTo("English Class"),
                () -> assertThat(firstRoom.get("next_event").get("start").asString())
                        .isEqualTo("2026-11-30T15:00:00Z"),
                () -> assertThat(firstRoom.get("next_event").get("end").asString())
                        .isEqualTo("2026-11-30T16:00:00Z"),
                () -> assertThat(firstRoom.get("next_event").get("organizer").asString())
                        .isEqualTo("Ines Teacher"),
                () -> assertThat(firstRoom.get("schedule_today").isArray()).isTrue(),
                () -> assertThat(firstRoom.get("schedule_today").size()).isEqualTo(3),
                () -> assertThat(firstRoom.get("schedule_today").get(0).get("title").asString())
                        .isEqualTo("Mathematics Class"),
                () -> assertThat(firstRoom.get("schedule_today").get(0).get("start").asString())
                        .isEqualTo("2026-11-30T08:00:00Z"),
                () -> assertThat(firstRoom.get("schedule_today").get(0).get("end").asString())
                        .isEqualTo("2026-11-30T10:00:00Z"),
                () -> assertThat(firstRoom.get("schedule_today").get(0).get("organizer").asString())
                .isEqualTo("Crazy Teacher"),
                () -> assertThat(firstRoom.get("schedule_today").get(1).get("title").asString())
                .isEqualTo("Hardware Class"),
                () -> assertThat(firstRoom.get("schedule_today").get(2).get("title").asString())
                        .isEqualTo("English Class")
        );
    }

    @Test
    void shouldSerializeRoomScheduleResponse() {
        EventDto englishClass = new EventDto(
                "English Class",
                Instant.parse("2026-11-30T15:00:00Z"),
                Instant.parse("2026-11-30T16:00:00Z"),
                "Ines Teacher"
        );
        EventDto mathematicsClass = new EventDto(
                "Mathematics Class",
                Instant.parse("2026-11-30T08:00:00Z"),
                Instant.parse("2026-11-30T10:00:00Z"),
                "Crazy Teacher"
        );
        EventDto hardwareClass = new EventDto(
                "Hardware Class",
                Instant.parse("2026-11-30T11:00:00Z"),
                Instant.parse("2026-11-30T12:00:00Z"),
                "Crazy Teacher"
        );
        RoomScheduleResponse response = new RoomScheduleResponse(
                "R-104",
                new PeriodDto(LocalDate.parse("2026-11-28"), LocalDate.parse("2026-11-30")),
                List.of(mathematicsClass, hardwareClass, englishClass)
        );

        String json = objectMapper.writeValueAsString(response);
        JsonNode root = objectMapper.readTree(json);
        JsonNode firstEvent = root.get("events").get(0);
        JsonNode secondEvent = root.get("events").get(1);
        JsonNode thirdEvent = root.get("events").get(2);

        assertAll("RoomScheduleResponse JSON verification",
                () -> assertThat(root.get("room_code").asString()).isEqualTo("R-104"),
                () -> assertThat(root.get("period").get("start").asString()).isEqualTo("2026-11-28"),
                () -> assertThat(root.get("period").get("end").asString()).isEqualTo("2026-11-30"),
                () -> assertThat(root.get("events").isArray()).isTrue(),
                () -> assertThat(root.get("events").size()).isEqualTo(3),
                () -> assertThat(firstEvent.get("title").asString()).isEqualTo("Mathematics Class"),
                () -> assertThat(firstEvent.get("start").asString()).isEqualTo("2026-11-30T08:00:00Z"),
                () -> assertThat(firstEvent.get("end").asString()).isEqualTo("2026-11-30T10:00:00Z"),
                () -> assertThat(firstEvent.get("organizer").asString()).isEqualTo("Crazy Teacher"),
                () -> assertThat(secondEvent.get("title").asString()).isEqualTo("Hardware Class"),
                () -> assertThat(thirdEvent.get("title").asString()).isEqualTo("English Class")
        );
    }

    @Test
    void shouldSerializeHealthResponse() {
        HealthResponse response = new HealthResponse(
                "UP",
                "1.0.0",
                true,
                false,
                Instant.parse("2026-11-30T14:29:45Z"),
                42L
        );

        String json = objectMapper.writeValueAsString(response);
        JsonNode root = objectMapper.readTree(json);

        assertAll("HealthResponse JSON verification",
                () -> assertThat(root.get("status").asString()).isEqualTo("UP"),
                () -> assertThat(root.get("version").asString()).isEqualTo("1.0.0"),
                () -> assertThat(root.get("google_admin_api_connected").asBoolean()).isTrue(),
                () -> assertThat(root.get("google_calendar_api_connected").asBoolean()).isFalse(),
                () -> assertThat(root.get("last_sync").asString()).isEqualTo("2026-11-30T14:29:45Z"),
                () -> assertThat(root.get("response_time_ms").asLong()).isEqualTo(42L)
        );
    }

    @Test
    void shouldSerializeErrorResponse() {
        ErrorResponse response = new ErrorResponse(
                new ErrorResponse.ErrorDetail(
                        "ROOM_NOT_FOUND",
                        "Room 'R-999' doesn't exist",
                        Instant.parse("2026-11-30T14:30:00Z")
                )
        );

        String json = objectMapper.writeValueAsString(response);
        JsonNode root = objectMapper.readTree(json);
        JsonNode error = root.get("error");

        assertAll("ErrorResponse JSON verification",
                () -> assertThat(root.has("error")).isTrue(),
                () -> assertThat(error.isObject()).isTrue(),
                () -> assertThat(error.get("code").asString()).isEqualTo("ROOM_NOT_FOUND"),
                () -> assertThat(error.get("message").asString()).isEqualTo("Room 'R-999' doesn't exist"),
                () -> assertThat(error.get("timestamp").asString()).isEqualTo("2026-11-30T14:30:00Z")
        );
    }
}
