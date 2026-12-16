package com.kinsingle.exception;

import com.kinsingle.model.ErrorResponse;
import com.kinsingle.model.NotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalException {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationErrors(MethodArgumentNotValidException ex){
        Map<String,String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(err ->
                errors.put(err.getField(), err.getDefaultMessage())
        );

        ErrorResponse errorResponse = new ErrorResponse(
                LocalDateTime.now(),
                "Validation Error",
                HttpStatus.BAD_REQUEST.value(),
                errors
        );

        return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDatabaseConstraints(DataIntegrityViolationException ex){
        String rootMessage = ex.getMostSpecificCause().getMessage();
        String userMessage = "Database constraint violation";

        if (rootMessage != null) {
            if (rootMessage.contains("fk_relativedetails_userid")) {
                userMessage = "Invalid userId: referenced user does not exist";
            } else if (rootMessage.contains("chk_userdetails_mobno")
                    || rootMessage.contains("chk_relativedetails_mobno")) {
                userMessage = "Mobile number must be 10 digits and cannot start with 0";
            } else if (rootMessage.contains("chk_userdetails_email")) {
                userMessage = "Invalid email format";
            } else if (rootMessage.toLowerCase().contains("unique") || rootMessage.toLowerCase().contains("duplicate")) {
                userMessage = "Duplicate entry: mobile number or email already exists";
            }
        }

        ErrorResponse response = new ErrorResponse(
                LocalDateTime.now(),
                userMessage,
                HttpStatus.CONFLICT.value(),
                null
        );

        return new ResponseEntity<>(response,HttpStatus.CONFLICT);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFoundException(NotFoundException ex){
        ErrorResponse response = new ErrorResponse(
                LocalDateTime.now(),
                ex.getMessage(),
                HttpStatus.NOT_FOUND.value(),
                null
        );
        return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
    }
}
