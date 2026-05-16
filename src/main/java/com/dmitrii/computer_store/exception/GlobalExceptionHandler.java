package com.dmitrii.computer_store.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String,Object> handleProductNotFound(
            ProductNotFoundException ex
    ){

        return Map.of(
                "timestamp", LocalDateTime.now(),
                "status",404,
                "error",ex.getMessage()
        );
    }

}