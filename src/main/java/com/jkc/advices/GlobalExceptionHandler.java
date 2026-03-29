package com.jkc.advices;

import com.jkc.exceptions.ResourceNotFoundException;
import com.jkc.exceptions.UserAlreadyExistException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, String> handleValidationException(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error -> {
            errors.put(error.getField(), error.getDefaultMessage());
        });

        return errors;
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public Map<String,String> handleResourceNotFoundException(ResourceNotFoundException ex){
        Map<String, String> errors = new HashMap<>();
        errors.put("success","false");
        errors.put("message",ex.getMessage());
        return errors;
    }

    @ExceptionHandler(UserAlreadyExistException.class)
    public Map<String,String> handleUserAlreadyExistException(UserAlreadyExistException ex){
        Map<String, String> errors = new HashMap<>();
        errors.put("success","false");
        errors.put("message",ex.getMessage());
        return errors;
    }
}
