package in.check.errors.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

// TODO ৪
@RestControllerAdvice
public class GlobalExceptionHandler {

    // সব error-এর একই আকার। fieldErrors শুধু validation-এ ভরা থাকে, বাকিতে null।
    // (লেকচারের ExceptionResponseDto-তে timestamp-ও ছিল; এখানে বাদ, যাতে output
    // মেলানো সহজ হয়)
    public record ErrorResponse(int statusCode, String error, String message, String path,
            Map<String, String> fieldErrors) {
    }

    // TODO ৫ (annotation)
    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(StudentNotFoundException ex, HttpServletRequest request) {
        ErrorResponse body = new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                ex.getMessage(),
                request.getRequestURI(), // TODO ৫: কোন URL-এ error হলো — request থেকে নাও
                null);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    // TODO ৬ (annotation)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex,
            HttpServletRequest request) {
        Map<String, String> fieldErrors = new HashMap<>();
        // TODO ৬: প্রতিটা field error থেকে field-এর নাম -> message map-এ ভরো
        ex.getBindingResult().getFieldErrors()
                .forEach(e -> fieldErrors.put(e.getField(), e.getDefaultMessage()));

        ErrorResponse body = new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.getReasonPhrase(),
                "Validation failed",
                request.getRequestURI(),
                fieldErrors);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    // TODO ৭ (annotation) — অজানা সব exception-এর safety net
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleAnything(Exception ex, HttpServletRequest request) {
        ErrorResponse body = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                "Something went wrong. Please try again later.", // ex.getMessage() না — ভেতরের খবর বাইরে যাবে না
                request.getRequestURI(),
                null);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }
}
