package com.sukriti.staybook.controller;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<String> handleConstraint(DataIntegrityViolationException e) {
        String msg = String.valueOf(e.getMostSpecificCause().getMessage());
        if (msg.contains("no_overlapping_bookings")) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("room is not available for these dates");
        }
        if (msg.contains("unique_room")) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("room number already exists in this hotel");
        }
        return ResponseEntity.badRequest().body("invalid data");
    }
}