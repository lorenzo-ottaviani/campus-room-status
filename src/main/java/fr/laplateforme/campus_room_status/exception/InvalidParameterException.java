package fr.laplateforme.campus_room_status.exception;

public class InvalidParameterException extends RuntimeException {
    public static final String ERROR_CODE = "INVALID_PARAMETER";

    public InvalidParameterException(String message) {
        super(message);
    }
}
