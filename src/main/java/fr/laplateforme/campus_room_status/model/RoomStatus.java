package fr.laplateforme.campus_room_status.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

public enum RoomStatus {
    AVAILABLE("available", "Room is free"),
    OCCUPIED("occupied", "Room already used"),
    UPCOMING ("upcoming", "Room will be used in less than 30 min"),
    MAINTENANCE( "maintenance", "Room in maintenance");

    private final String value;
    @Getter private final String description;

    RoomStatus(String value, String description) {
        this.value = value;
        this.description = description;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static RoomStatus fromValue(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Status value cannot be null or blank");
        }
        for (RoomStatus status : values()) {
            if (status.value.equalsIgnoreCase(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Invalid room status: " + value);
    }
}
