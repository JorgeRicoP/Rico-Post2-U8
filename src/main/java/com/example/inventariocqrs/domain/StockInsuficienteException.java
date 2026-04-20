package com.example.inventariocqrs.domain;

public class StockInsuficienteException extends RuntimeException {
    public StockInsuficienteException(String id, int disponible, int solicitado) {
        super("Stock insuficiente para producto " + id);
    }
}