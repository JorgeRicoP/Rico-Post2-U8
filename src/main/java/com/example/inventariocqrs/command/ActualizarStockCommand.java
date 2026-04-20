package com.example.inventariocqrs.command;
public record ActualizarStockCommand(
        String productoId,
        int delta, // positivo = incrementar, negativo = reducir
        String motivo // "compra", "venta", "ajuste"
) {}
