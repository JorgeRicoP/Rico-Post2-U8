package com.example.inventariocqrs.command.repository;

import com.example.inventariocqrs.domain.Producto;
import com.example.inventariocqrs.domain.ProductoId;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class ProductoWriteRepositoryImpl implements ProductoWriteRepository {

    private final Map<String, Producto> baseDatos = new HashMap<>();

    @Override
    public void guardar(Producto producto) {
        baseDatos.put(producto.getId().valor(), producto);
    }

    @Override
    public Optional<Producto> buscarPorId(ProductoId id) {
        return Optional.ofNullable(baseDatos.get(id.valor()));
    }

    @Override
    public void eliminar(ProductoId id) {
        baseDatos.remove(id.valor());
    }
    public Map<String, Producto> getBaseDatos() {
        return baseDatos;
    }
}