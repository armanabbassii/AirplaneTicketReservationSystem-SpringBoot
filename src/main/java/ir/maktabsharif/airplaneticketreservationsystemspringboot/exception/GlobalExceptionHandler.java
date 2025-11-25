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
    private ExceptionResponse buildResponse(
            String message,
            HttpStatus status,
            HttpServletRequest request
    ) {

        ExceptionResponse exceptionResponse = new ExceptionResponse();
        exceptionResponse.setMessage(message);
        exceptionResponse.setPath(request.getRequestURI());
        exceptionResponse.setStatus(status.value());
        exceptionResponse.setTimestamp(Instant.now().toString());
        exceptionResponse.setError(status.getReasonPhrase());
        return exceptionResponse;

    }

    @ExceptionHandler(FlightException.class)
    public ResponseEntity<ExceptionResponse> handlePurchaseException(
            PurchaseException ex, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(buildResponse(ex.getMessage(), HttpStatus.BAD_REQUEST, request));
    }

    @ExceptionHandler(UserException.class)
    public ResponseEntity<ExceptionResponse> handleUserException(
            UserException ex, HttpServletRequest request) {

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(buildResponse(ex.getMessage(), HttpStatus.BAD_REQUEST, request));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> handleGeneralException(
            Exception ex, HttpServletRequest request) {

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(buildResponse("Internal Server Error", HttpStatus.INTERNAL_SERVER_ERROR, request));
    }
}



