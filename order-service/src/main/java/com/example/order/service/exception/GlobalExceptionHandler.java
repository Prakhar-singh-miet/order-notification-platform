package com.example.order.service.exception;

import jakarta.persistence.NoResultException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.Map;
import java.util.logging.LogManager;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger logger= LoggerFactory.getLogger(GlobalExceptionHandler.class);
    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<Map<String,String>> notFound(OrderNotFoundException ex)
    {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error",ex.getMessage()));
    }
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorResponse> urlNotFound(NoResourceFoundException exception)
    {
          return build(HttpStatus.NOT_FOUND,"ye url exist nhi krta");
    }

    private ResponseEntity<ErrorResponse> build(HttpStatus status,String message)
    {
        return ResponseEntity.status(status)
                .body(new ErrorResponse(status.value(), status.getReasonPhrase(),message));
    }
     @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> unexpected(Exception exception)
    {
        logger.error("Unexpected error",exception);
         return build(HttpStatus.INTERNAL_SERVER_ERROR,"kuch glt hogya hai baad me tru krna");
    }
}
