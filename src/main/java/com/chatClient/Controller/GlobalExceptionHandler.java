package com.chatClient.Controller;

import com.chatClient.exception.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDate;
import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    public record ApiError(int status,String error, String message, LocalDateTime timestamp){
        @ExceptionHandler(ResourceNotFoundException.class)
        public ResponseEntity<ApiError>handlenotfound(ResourceNotFoundException ex){
            ApiError body= new ApiError(HttpStatus.NOT_FOUND.value(), ex.getMessage(),"Not found",LocalDateTime.now());
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
        }
        @ExceptionHandler(Exception.class)
        public ResponseEntity<ApiError>handleTypeMismatch(MethodArgumentTypeMismatchException ex){
            String message = String.format("Invalid value '%s' for parameter '%s'", ex.getValue(), ex.getName());
            ApiError body=new ApiError(HttpStatus.BAD_REQUEST.value(), ex.getMessage()
            ,"Bad Request",LocalDateTime.now());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
        }
        @ExceptionHandler(Exception.class)
        public ResponseEntity<ApiError>handleGeneric(Exception ex){
            ApiError body = new ApiError(
                    HttpStatus.INTERNAL_SERVER_ERROR.value(),"Internal Server Error",ex.getMessage(),LocalDateTime.now());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
        }

    }
}
