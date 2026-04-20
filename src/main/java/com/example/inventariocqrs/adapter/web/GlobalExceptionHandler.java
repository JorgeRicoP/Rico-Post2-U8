package com.example.inventariocqrs.adapter.web;

import com.example.inventariocqrs.domain.StockInsuficienteException;
import com.example.inventariocqrs.domain.ProductoNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(StockInsuficienteException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleStock(StockInsuficienteException ex) {
        return Map.of("error", ex.getMessage());
    }

    @ExceptionHandler(ProductoNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleNotFound(Exception ex) {
        return Map.of("error", ex.getMessage());
    }
}