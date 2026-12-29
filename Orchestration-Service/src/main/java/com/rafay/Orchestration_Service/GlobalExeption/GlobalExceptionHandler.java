
package com.rafay.Orchestration_Service.GlobalExeption;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NoNearbyUsersException.class)
    public ResponseEntity<Map<String, Object>> handleNoUsers(NoNearbyUsersException e) {
        return ResponseEntity.ok(Map.of(
                "message", "No nearby users found",
                "nearbyUserIds", List.of()
        ));
    }
}