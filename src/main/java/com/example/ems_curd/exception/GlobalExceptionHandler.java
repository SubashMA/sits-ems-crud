package com.example.ems_curd.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationException(
            MethodArgumentNotValidException ex){
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(
                error -> errors.put(error.getField(), error.getDefaultMessage()));

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(EmailExist.class)
    public ResponseEntity<Map<String, String>> handleEmailAlreadyExistsException(
            EmailExist ex){
        Map<String, String> errors = new HashMap<>();

        errors.put("Message", "Email Already Exists");
        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(EmployeeNotFound.class)
    public ResponseEntity<Map<String, String>> handleStudentNotFoundException(
            EmployeeNotFound ex){
        Map<String, String> errors = new HashMap<>();

        errors.put("Message", "Email Not Found");
        return ResponseEntity.badRequest().body(errors);
    }
}
