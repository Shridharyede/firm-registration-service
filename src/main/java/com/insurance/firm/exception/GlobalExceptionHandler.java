package com.insurance.firm.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DuplicateFirmException.class)
    public ResponseEntity<Map<String,String>> handleDuplicate(
            DuplicateFirmException e ){
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("message",e.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public  ResponseEntity<Map<String,String>> handleValidation(
            MethodArgumentNotValidException exception
    ){
        String errors = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(e -> e.getField() +": " +e.getDefaultMessage())
                .distinct()
                .collect(Collectors.joining("; "));

        return  ResponseEntity.badRequest()
                .body(Map.of("message",errors));
    }
}
