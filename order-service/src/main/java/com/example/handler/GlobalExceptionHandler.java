package com.example.handler;

import com.example.aop.Logging;
import com.example.handler.exceptions.InsufficientProductsException;
import com.example.handler.exceptions.InvalidStatusTypeException;
import com.example.handler.exceptions.InventoryServiceIsUnavailableException;
import com.example.handler.exceptions.OrderNotFoundException;
import com.example.handler.exceptions.ProductQuantityLimitExceedException;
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

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<ExceptionBody> handleOrderNotFoundException(OrderNotFoundException e) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ExceptionBody.builder()
                        .status(HttpStatus.NOT_FOUND.value())
                        .error(HttpStatus.NOT_FOUND.getReasonPhrase())
                        .requestId(Logging.getTransactionId())
                        .message(e.getMessage())
                        .build());
    }

    @ExceptionHandler(InvalidStatusTypeException.class)
    public ResponseEntity<ExceptionBody> handleInvalidStatusTypeException(InvalidStatusTypeException e) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ExceptionBody.builder()
                        .status(HttpStatus.BAD_REQUEST.value())
                        .error(HttpStatus.BAD_REQUEST.getReasonPhrase())
                        .requestId(Logging.getTransactionId())
                        .message(e.getMessage())
                        .build());
    }

    @ExceptionHandler(InsufficientProductsException.class)
    public ResponseEntity<ExceptionBody> handleInsufficientProductsException(InsufficientProductsException e) {
        return ResponseEntity
                .status(HttpStatus.NOT_ACCEPTABLE)
                .body(ExceptionBody.builder()
                        .status(HttpStatus.NOT_ACCEPTABLE.value())
                        .error(HttpStatus.NOT_ACCEPTABLE.getReasonPhrase())
                        .requestId(Logging.getTransactionId())
                        .message(e.getMessage())
                        .build());
    }

    @ExceptionHandler(InventoryServiceIsUnavailableException.class)
    public ResponseEntity<ExceptionBody> handleInventoryServiceIsUnavailable(InventoryServiceIsUnavailableException e) {
        return ResponseEntity
                .status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(ExceptionBody.builder()
                        .status(HttpStatus.SERVICE_UNAVAILABLE.value())
                        .error(HttpStatus.SERVICE_UNAVAILABLE.getReasonPhrase())
                        .requestId(Logging.getTransactionId())
                        .message(e.getMessage())
                        .build());
    }


    @ExceptionHandler(ProductQuantityLimitExceedException.class)
    public ResponseEntity<ExceptionBody> handleProductQuantityLimitExceeded(ProductQuantityLimitExceedException e) {
        return ResponseEntity
                .status(HttpStatus.SEE_OTHER)
                .body(ExceptionBody.builder()
                        .status(HttpStatus.SEE_OTHER.value())
                        .error(HttpStatus.SEE_OTHER.getReasonPhrase())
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


//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<ExceptionBody> handleException(Exception e) {
//        return ResponseEntity
//                .status(HttpStatus.INTERNAL_SERVER_ERROR)
//                .body(ExceptionBody.builder()
//                        .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
//                        .error(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase())
//                        .requestId(Logging.getTransactionId())
//                        .message(e.getMessage())
//                        .build()
//                );
//    }

}
