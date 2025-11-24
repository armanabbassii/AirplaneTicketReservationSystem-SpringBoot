package ir.maktabsharif.airplaneticketreservationsystemspringboot.exception;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(FlightException.class)
    public ResponseEntity<ExceptionResponse> handleFlightException(FlightException f, HttpServletRequest request) {
        ExceptionResponse exceptionResponse = new ExceptionResponse();
        exceptionResponse.setMessage(f.getMessage());
        exceptionResponse.setPath(request.getRequestURI());
        exceptionResponse.setStatus(500);
        exceptionResponse.setTimestamp(Instant.now().toString());
        exceptionResponse.setError(HttpStatus.BAD_REQUEST.toString());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exceptionResponse);
    }
}
