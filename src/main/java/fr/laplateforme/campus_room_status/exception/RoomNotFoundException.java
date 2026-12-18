package fr.laplateforme.campus_room_status.exception;

public class RoomNotFoundException extends RuntimeException {
    public static final String ERROR_CODE = "ROOM_NOT_FOUND";

    public RoomNotFoundException(String roomCode) {
        super("Room '" + roomCode + "' not found");
    }
}
