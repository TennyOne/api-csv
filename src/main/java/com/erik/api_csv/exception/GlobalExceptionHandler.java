package com.erik.api_csv.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler
    public ResponseEntity<String> handle(RuntimeException ex) {
        return ResponseEntity
                .internalServerError()
                .body(ex.getMessage());

    }
}