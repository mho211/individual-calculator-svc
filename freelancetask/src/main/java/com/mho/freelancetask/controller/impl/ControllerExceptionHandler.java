package com.mho.freelancetask.controller.impl;

import com.mho.freelancetask.controller.dto.ErrorResponseDTO;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class ControllerExceptionHandler {

    @ExceptionHandler(ArithmeticException.class)
    public ResponseEntity<ErrorResponseDTO> handleArithmeticException(ArithmeticException exception) {
        log.error("Exception occurred: {}", exception.getMessage());

        // Return a generic error response
        return ResponseEntity.status(400).body(new ErrorResponseDTO(exception.getMessage()));
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponseDTO> handleConstraintViolationException(ConstraintViolationException exception) {
        log.error("Exception occurred: {}", exception.getMessage());

        // Return a generic error response
        return ResponseEntity.status(400).body(new ErrorResponseDTO(exception.getMessage()));
    }
}
