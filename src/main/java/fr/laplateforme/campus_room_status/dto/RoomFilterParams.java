package fr.laplateforme.campus_room_status.dto;

import jakarta.validation.constraints.Min;
import org.springframework.web.bind.annotation.BindParam;

public record RoomFilterParams(
        String building,
        String type,
        String status,
        @Min(0) @BindParam("capacity_min") Integer capacityMin,
        @Min(0) @BindParam("capacity_max") Integer capacityMax,
        String sort,
        String order
) {}
