package com.automobile.project.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // ==========================================
    // Resource Not Found
    // ==========================================

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(
            ResourceNotFoundException ex) {

        ErrorResponse error = new ErrorResponse(

                LocalDateTime.now(),

                HttpStatus.NOT_FOUND.value(),

                "NOT FOUND",

                ex.getMessage()

        );

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    // ==========================================
    // Duplicate Model
    // ==========================================

    @ExceptionHandler(DuplicateModelException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateModel(

            DuplicateModelException ex) {

        ErrorResponse error = new ErrorResponse(

                LocalDateTime.now(),

                HttpStatus.CONFLICT.value(),

                "CONFLICT",

                ex.getMessage()

        );

        return new ResponseEntity<>(error, HttpStatus.CONFLICT);

    }

    // ==========================================
    // Validation Errors
    // ==========================================

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> validationErrors(

            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        for (FieldError fieldError :

                ex.getBindingResult().getFieldErrors()) {

            errors.put(

                    fieldError.getField(),

                    fieldError.getDefaultMessage()

            );

        }

        return ResponseEntity.badRequest().body(errors);

    }

    // ==========================================
    // Runtime Exception
    // ==========================================

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> runtimeException(

            RuntimeException ex) {

        ErrorResponse error = new ErrorResponse(

                LocalDateTime.now(),

                HttpStatus.BAD_REQUEST.value(),

                "BAD REQUEST",

                ex.getMessage()

        );

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);

    }

    // ==========================================
    // Exception
    // ==========================================

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> exception(

            Exception ex) {

        ErrorResponse error = new ErrorResponse(

                LocalDateTime.now(),

                HttpStatus.INTERNAL_SERVER_ERROR.value(),

                "INTERNAL SERVER ERROR",

                ex.getMessage()

        );

        return new ResponseEntity<>(error,

                HttpStatus.INTERNAL_SERVER_ERROR);

    }

}