package com.recipeassistant.backend.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler{

    private Map<String, Object> buildErrorResponse(String message, HttpStatus status){
        Map<String, Object> error = new HashMap<>();

        error.put("timestamp : ", LocalDateTime.now());
        error.put("status : ", status.value());
        error.put("error : ", status.getReasonPhrase());
        error.put("message : ", message);

       return error;
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<?>  handleUserAlreadyExists(UserAlreadyExistsException ex){
        return new ResponseEntity<>(buildErrorResponse(ex.getMessage(), HttpStatus.BAD_REQUEST), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<?> handleUserNotFound(UserNotFoundException ex) {
        return new ResponseEntity<>(buildErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<?> handleInvalidCredentials(InvalidCredentialsException ex) {
        return new ResponseEntity<>(buildErrorResponse(ex.getMessage(), HttpStatus.UNAUTHORIZED), HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(Exception.class) // fallback
    public ResponseEntity<?> handleGeneralException(Exception ex) {
        return new ResponseEntity<>(buildErrorResponse("Internal Server Error", HttpStatus.INTERNAL_SERVER_ERROR),
                HttpStatus.INTERNAL_SERVER_ERROR);
    }
}