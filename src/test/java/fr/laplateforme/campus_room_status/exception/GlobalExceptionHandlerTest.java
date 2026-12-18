package fr.laplateforme.campus_room_status.exception;

import fr.laplateforme.campus_room_status.dto.ErrorResponse;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Path;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void shouldHandleRoomNotFoundException() {
        RoomNotFoundException error = new RoomNotFoundException("R-999");
        ResponseEntity<ErrorResponse> response = handler.handleRoomNotFound(error);

        assertThat(response.getBody()).isNotNull();
        ErrorResponse.ErrorDetail detail = response.getBody().error();

        assertAll("Room Not Found Exception verification",
                () -> assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND),
                () -> assertThat(detail.code()).isEqualTo(RoomNotFoundException.ERROR_CODE),
                () -> assertThat(detail.message()).isEqualTo("Room 'R-999' not found"),
                () -> assertThat(detail.timestamp()).isNotNull()
        );
    }

    @Test
    void shouldHandleInvalidParameterException() {
        InvalidParameterException error = new InvalidParameterException("Frozen carrot");
        ResponseEntity<ErrorResponse> response = handler.handleInvalidParameter(error);

        assertThat(response.getBody()).isNotNull();
        ErrorResponse.ErrorDetail detail = response.getBody().error();

        assertAll("Invalid Parameter Exception verification",
                () -> assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST),
                () -> assertThat(detail.code()).isEqualTo(InvalidParameterException.ERROR_CODE),
                () -> assertThat(detail.message()).isEqualTo("Frozen carrot"),
                () -> assertThat(detail.timestamp()).isNotNull()
        );
    }

    @Test
    void shouldHandleMethodArgumentTypeMismatchException() {
        MethodArgumentTypeMismatchException mismatch = mock(MethodArgumentTypeMismatchException.class);
        when(mismatch.getName()).thenReturn("capacity_min");
        when(mismatch.getValue()).thenReturn("abc");

        ResponseEntity<ErrorResponse> response = handler.handleMethodArgumentTypeMismatch(mismatch);

        assertThat(response.getBody()).isNotNull();
        ErrorResponse.ErrorDetail detail = response.getBody().error();

        assertAll("Method Argument Type Mismatch Exception verification",
                () -> assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST),
                () -> assertThat(detail.code()).isEqualTo(InvalidParameterException.ERROR_CODE),
                () -> assertThat(detail.message()).isEqualTo("Value 'abc' is invalid for parameter 'capacity_min'"),
                () -> assertThat(detail.timestamp()).isNotNull()
        );
    }

    @Test
    void shouldHandleMissingServletRequestParameterException() {
        MissingServletRequestParameterException error = new MissingServletRequestParameterException("start", "LocalDate");
        ResponseEntity<ErrorResponse> response = handler.handleMissingServletRequestParameter(error);

        assertThat(response.getBody()).isNotNull();
        ErrorResponse.ErrorDetail detail = response.getBody().error();

        assertAll("Missing Servlet Request Parameter Exception verification",
                () -> assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST),
                () -> assertThat(detail.code()).isEqualTo(InvalidParameterException.ERROR_CODE),
                () -> assertThat(detail.message()).isEqualTo("Parameter 'start' is required"),
                () -> assertThat(detail.timestamp()).isNotNull()
        );
    }

    @Test
    void shouldFormatConstraintViolationsWhenPresent() {
        ConstraintViolation<?> violation = mock(ConstraintViolation.class);
        Path path = mock(Path.class);
        when(path.toString()).thenReturn("capacityMin");
        when(violation.getPropertyPath()).thenReturn(path);
        when(violation.getMessage()).thenReturn("must be greater than or equal to 0");

        ConstraintViolationException error = new ConstraintViolationException("Validation failed", Set.of(violation));
        ResponseEntity<ErrorResponse> response = handler.handleConstraintViolation(error);

        assertThat(response.getBody()).isNotNull();
        ErrorResponse.ErrorDetail detail = response.getBody().error();

        assertAll("Constraint Violation with details verification",
                () -> assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST),
                () -> assertThat(detail.code()).isEqualTo(InvalidParameterException.ERROR_CODE),
                () -> assertThat(detail.message()).isEqualTo("capacityMin: must be greater than or equal to 0"),
                () -> assertThat(detail.timestamp()).isNotNull()
        );
    }

    @Test
    void shouldReturnFallbackMessageWhenConstraintViolationsAreEmpty() {
        ConstraintViolationException error = new ConstraintViolationException("must be greater than or equal to 0",
                Set.of());
        ResponseEntity<ErrorResponse> response = handler.handleConstraintViolation(error);

        assertThat(response.getBody()).isNotNull();
        ErrorResponse.ErrorDetail detail = response.getBody().error();

        assertAll("Constraint Violation Exception verification",
                () -> assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST),
                () -> assertThat(detail.code()).isEqualTo(InvalidParameterException.ERROR_CODE),
                () -> assertThat(detail.message()).isEqualTo("Invalid request parameters"),
                () -> assertThat(detail.timestamp()).isNotNull()
        );
    }

    @Test
    void shouldHandleMethodArgumentNotValidException() {
        MethodArgumentNotValidException error = mock(MethodArgumentNotValidException.class);
        BindingResult bindingResult = mock(BindingResult.class);
        FieldError fieldError = new FieldError("request", "start", "must not be null");

        when(error.getBindingResult()).thenReturn(bindingResult);
        when(bindingResult.getFieldErrors()).thenReturn(List.of(fieldError));

        ResponseEntity<ErrorResponse> response = handler.handleMethodArgumentNotValid(error);

        assertThat(response.getBody()).isNotNull();
        ErrorResponse.ErrorDetail detail = response.getBody().error();

        assertAll("Method Argument Not Valid Exception verification",
                () -> assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST),
                () -> assertThat(detail.code()).isEqualTo(InvalidParameterException.ERROR_CODE),
                () -> assertThat(detail.message()).isEqualTo("start: must not be null"),
                () -> assertThat(detail.timestamp()).isNotNull()
        );
    }

    @Test
    void shouldHandleNoResourceFoundException() {
        NoResourceFoundException error = mock(NoResourceFoundException.class);
        when(error.getResourcePath()).thenReturn("api/unknown");

        ResponseEntity<ErrorResponse> response = handler.handleNoResourceFound(error);

        assertThat(response.getBody()).isNotNull();
        ErrorResponse.ErrorDetail detail = response.getBody().error();

        assertAll("No Resource Found Exception verification",
                () -> assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND),
                () -> assertThat(detail.code()).isEqualTo("RESOURCE_NOT_FOUND"),
                () -> assertThat(detail.message()).isEqualTo("Resource 'api/unknown' not found"),
                () -> assertThat(detail.timestamp()).isNotNull()
        );
    }

    @Test
    void shouldHandleGenericException() {
        RuntimeException error = new RuntimeException("Database secret connection string");
        ResponseEntity<ErrorResponse> response = handler.handleException(error);

        assertThat(response.getBody()).isNotNull();
        ErrorResponse.ErrorDetail detail = response.getBody().error();

        assertAll("Generic Exception verification",
                () -> assertThat(response.getStatusCode()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR),
                () -> assertThat(detail.code()).isEqualTo("INTERNAL_SERVER_ERROR"),
                () -> assertThat(detail.message()).isEqualTo("An unexpected internal error occurred"),
                () -> assertThat(detail.message()).doesNotContain("Database secret connection string"),
                () -> assertThat(detail.timestamp()).isNotNull()
        );
    }
}
