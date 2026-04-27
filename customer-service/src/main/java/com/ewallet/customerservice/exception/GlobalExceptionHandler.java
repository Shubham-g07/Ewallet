package com.ewallet.customerservice.exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler({CustomerException.class, LoginException.class, RuntimeException.class})
    public ResponseEntity<Map<String,Object>> handleException(RuntimeException ex) {
        Map<String,Object> err = new HashMap<>();
        err.put("timestamp", LocalDateTime.now().toString());
        err.put("message", ex.getMessage());
        return new ResponseEntity<>(err, HttpStatus.BAD_REQUEST);
    }
}
