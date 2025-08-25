package com.example.handlers;

import com.example.aop.Logging;
import com.example.handlers.exceptions.CustomerNotFoundException;
import com.example.handlers.exceptions.InvalidTokenTypeException;
import com.example.handlers.exceptions.TokenExpiredException;
import com.example.handlers.exceptions.UserHasAccountException;
import com.example.handlers.exceptions.UserNotFoundException;
import com.example.handlers.exceptions.UsernameGenerateException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ExceptionBody> handleUserNotFound(UserNotFoundException e) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ExceptionBody.builder()
                        .status(HttpStatus.NOT_FOUND.value())
                        .error(HttpStatus.NOT_FOUND.getReasonPhrase())
                        .requestId(Logging.getTransactionId())
                        .message(e.getMessage())
                        .build());
    }

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<ExceptionBody> handleCustomerNotFoundException(CustomerNotFoundException e) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ExceptionBody.builder()
                        .status(HttpStatus.NOT_FOUND.value())
                        .error(HttpStatus.NOT_FOUND.getReasonPhrase())
                        .requestId(Logging.getTransactionId())
                        .message(e.getMessage())
                        .build());
    }

    @ExceptionHandler(UsernameGenerateException.class)
    public ResponseEntity<ExceptionBody> handleUsernameGenerate(UsernameGenerateException e) {
        return ResponseEntity
                .status(HttpStatus.SEE_OTHER)
                .body(ExceptionBody.builder()
                        .status(HttpStatus.SEE_OTHER.value())
                        .error(HttpStatus.SEE_OTHER.getReasonPhrase())
                        .requestId(Logging.getTransactionId())
                        .message(e.getMessage())
                        .build());
    }

    @ExceptionHandler(TokenExpiredException.class)
    public ResponseEntity<ExceptionBody> handleTokenExpiredException(TokenExpiredException e) {
        return ResponseEntity
                .status(HttpStatus.UPGRADE_REQUIRED)
                .body(ExceptionBody.builder()
                        .status(HttpStatus.UPGRADE_REQUIRED.value())
                        .error(HttpStatus.UPGRADE_REQUIRED.getReasonPhrase())
                        .requestId(Logging.getTransactionId())
                        .message(e.getMessage())
                        .build());
    }

    @ExceptionHandler(InvalidTokenTypeException.class)
    public ResponseEntity<ExceptionBody> handleInvalidTokenType(InvalidTokenTypeException e) {
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(ExceptionBody.builder()
                        .status(HttpStatus.UNAUTHORIZED.value())
                        .error(HttpStatus.UNAUTHORIZED.getReasonPhrase())
                        .requestId(Logging.getTransactionId())
                        .message(e.getMessage())
                        .build());
    }

    @ExceptionHandler(UserHasAccountException.class)
    public ResponseEntity<ExceptionBody> handleUserHasAccountException(UserHasAccountException e) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ExceptionBody.builder()
                        .status(HttpStatus.BAD_REQUEST.value())
                        .error(HttpStatus.BAD_REQUEST.getReasonPhrase())
                        .requestId(Logging.getTransactionId())
                        .message(e.getMessage())
                        .build());
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionBody> handleMethodArgumentNotValid(MethodArgumentNotValidException e) {

        Map<String, String> errors = new HashMap<>();

        for (FieldError fieldError : e.getBindingResult().getFieldErrors()) {
            errors.put(fieldError.getField(), fieldError.getDefaultMessage());
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                ExceptionBody.builder()
                        .status(HttpStatus.BAD_REQUEST.value())
                        .error(HttpStatus.BAD_REQUEST.getReasonPhrase())
                        .requestId(Logging.getTransactionId())
                        .message(errors.values().toString())
                        .build()
        );
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ExceptionBody> handleConstraintViolation(ConstraintViolationException e) {

        Map<String, String> errors = new HashMap<>();
        e.getConstraintViolations().forEach(violation ->
                errors.put(violation.getPropertyPath().toString(), violation.getMessage()));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                ExceptionBody.builder()
                        .status(HttpStatus.BAD_REQUEST.value())
                        .error(HttpStatus.BAD_REQUEST.getReasonPhrase())
                        .requestId(Logging.getTransactionId())
                        .message(errors.values().toString())
                        .build()
        );
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ExceptionBody> handleJsonParsingException(HttpMessageNotReadableException e) {
        Map<String, String> error = new HashMap<>();
        error.put("error", "Invalid date format: " + e.getMostSpecificCause().getMessage() + ". Must be yyyy-MM-dd");

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                ExceptionBody.builder()
                        .status(HttpStatus.BAD_REQUEST.value())
                        .error(HttpStatus.BAD_REQUEST.getReasonPhrase())
                        .requestId(Logging.getTransactionId())
                        .message(error.values().toString())
                        .build()
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionBody> handleException(Exception e) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ExceptionBody.builder()
                        .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                        .error(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase())
                        .requestId(Logging.getTransactionId())
                        .message(e.getMessage())
                        .build()
                );
    }

}
