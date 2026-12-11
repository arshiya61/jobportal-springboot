package com.arshiya.jobportal.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.dao.DataIntegrityViolationException;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationException(
            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        for (FieldError error : ex.getBindingResult().getFieldErrors()) {

            String fieldName = error.getField();
            String errorMessage = error.getDefaultMessage();

            errors.put(fieldName, errorMessage);
        }

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errors);
    }
    @ExceptionHandler(JobNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleJobNotFoundException(
            JobNotFoundException ex) {

        Map<String, Object> errors = new HashMap<>();

        errors.put("status", 404);
        errors.put("message", ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(errors);
    }
    @ExceptionHandler(RecruiterNotFoundException.class)
    public ResponseEntity<Map<String, Object>>
    handleRecruiterNotFoundException(RecruiterNotFoundException ex) {

        Map<String, Object> errors = new HashMap<>();

        errors.put("status", 404);
        errors.put("message", ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(errors);
    }
    @ExceptionHandler(DuplicateEmailException.class)
    public ResponseEntity<Map<String, Object>>
    handleDuplicateEmailException(DuplicateEmailException ex) {

        Map<String, Object> errors = new HashMap<>();

        errors.put("status", 409);
        errors.put("message", ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(errors);
    }
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, Object>>
    handleDataIntegrityViolation(DataIntegrityViolationException ex) {

        Map<String, Object> errors = new HashMap<>();

        errors.put("status", 409);
        errors.put("message",
                "The request conflicts with a database constraint");

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(errors);
    }
}
