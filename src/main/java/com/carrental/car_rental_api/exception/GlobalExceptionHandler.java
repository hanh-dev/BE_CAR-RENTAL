package com.carrental.car_rental_api.exception;

import com.carrental.car_rental_api.dto.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    
    // Handle Resource Not Found
    // Handle Resource Not Found
    // @ExceptionHandler(ResourceNotFoundException.class)
    // public ResponseEntity<ApiResponse> handleResourceNotFoundException(
    //         ResourceNotFoundException ex,
    //         WebRequest request) {
        
    //     ApiResponse error = ApiResponse.builder()
    //             .timestamp(LocalDateTime.now())
    //             .status(HttpStatus.NOT_FOUND.value())
    //             .error("Not Found")
    //             .message(ex.getMessage())
    //             .path(request.getDescription(false).replace("uri=", ""))
    //             .build();
        
    //     return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    // }
    // Handle Bad Request
    // @ExceptionHandler(BadRequestException.class)
    // public ResponseEntity<ErrorResponse> handleBadRequestException(
    //         BadRequestException ex,
    //         WebRequest request) {
        
    //     ErrorResponse error = ErrorResponse.builder()
    //             .timestamp(LocalDateTime.now())
    //             .status(HttpStatus.BAD_REQUEST.value())
    //             .error("Bad Request")
    //             .message(ex.getMessage())
    //             .path(request.getDescription(false).replace("uri=", ""))
    //             .build();
        
    //     return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    // }
    
    // // Handle Duplicate Resource
    // @ExceptionHandler(DuplicateResourceException.class)
    // public ResponseEntity<ErrorResponse> handleDuplicateResourceException(
    //         DuplicateResourceException ex,
    //         WebRequest request) {
        
    //     ErrorResponse error = ErrorResponse.builder()
    //             .timestamp(LocalDateTime.now())
    //             .status(HttpStatus.CONFLICT.value())
    //             .error("Conflict")
    //             .message(ex.getMessage())
    //             .path(request.getDescription(false).replace("uri=", ""))
    //             .build();
        
    //     return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    // }
    
    // Handle Validation Errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationExceptions(
            MethodArgumentNotValidException ex,
            WebRequest request) {
        
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        
        Map<String, Object> response = new HashMap<>();
        response.put("timestamp", LocalDateTime.now());
        response.put("status", HttpStatus.BAD_REQUEST.value());
        response.put("error", "Validation Failed");
        response.put("message", "Invalid request parameters");
        return null;
    }
}