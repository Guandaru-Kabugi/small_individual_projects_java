package com.learning.Multipart.controller;

import com.learning.Multipart.utility.ApiResponse;
import com.learning.Multipart.utility.ResponseType;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.IOException;

@RestControllerAdvice
public class GlobalErrorHandler {

    @ExceptionHandler(IOException.class)
    public ResponseEntity<ApiResponse<Object>> handleException(Exception ex){
        ApiResponse<Object> response = new ApiResponse<>(null, ResponseType.FAILURE, ex.getMessage(), null);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleException(RuntimeException ex){
        ApiResponse<Object> response = new ApiResponse<>(null, ResponseType.FAILURE, ex.getMessage(), null);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleException(EntityNotFoundException ex){
        ApiResponse<Object> response = new ApiResponse<>(null, ResponseType.FAILURE, ex.getMessage(), null);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

}
