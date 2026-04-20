package com.example.inventariocqrs.query.handler;

import com.example.inventariocqrs.query.BuscarProductoQuery;
import com.example.inventariocqrs.query.model.ProductoView;
import com.example.inventariocqrs.query.repository.ProductoReadRepository;
import org.springframework.stereotype.Component;

@Component
public class BuscarProductoQueryHandler {

    private final ProductoReadRepository repo;

    public BuscarProductoQueryHandler(ProductoReadRepository repo) {
        this.repo = repo;
    }

    public ProductoView handle(BuscarProductoQuery query) {
        return repo.buscarPorId(query.id())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }
}