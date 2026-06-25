package rajeev.binary.teams.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, Object>> handleRuntimeException(RuntimeException e) {
        // Check if it's our storage limit exception
        if (e.getMessage() != null && e.getMessage().contains("Please update your storage")) {
            Map<String, Object> response = new HashMap<>();
            response.put("status", false);
            response.put("statusCode", 402); // 402 Payment Required
            response.put("message", e.getMessage());
            response.put("url", null);

            return ResponseEntity.status(402).body(response);
        }

        // Fallback for other RuntimeExceptions (Optional)
        Map<String, Object> fallbackResponse = new HashMap<>();
        fallbackResponse.put("status", false);
        fallbackResponse.put("statusCode", 500);
        fallbackResponse.put("message", e.getMessage());
        return ResponseEntity.status(500).body(fallbackResponse);
    }
}