package com.example.inventariocqrs.query.repository;

import com.example.inventariocqrs.command.repository.ProductoWriteRepositoryImpl;
import com.example.inventariocqrs.domain.Producto;
import com.example.inventariocqrs.query.model.ProductoView;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class ProductoReadRepositoryImpl implements ProductoReadRepository {

    private final ProductoWriteRepositoryImpl writeRepo;

    public ProductoReadRepositoryImpl(ProductoWriteRepositoryImpl writeRepo) {
        this.writeRepo = writeRepo;
    }

    @Override
    public List<ProductoView> buscarTodos() {
        return writeRepo.getBaseDatos().values().stream()
                .map(this::toView)
                .toList();
    }

    @Override
    public java.util.Optional<ProductoView> buscarPorId(String id) {
        return writeRepo.getBaseDatos().values().stream()
                .filter(p -> p.getId().valor().equals(id))
                .findFirst()
                .map(this::toView);
    }

    private ProductoView toView(Producto p) {
        return ProductoView.from(
                p.getId().valor(),
                p.getNombre(),
                p.getCategoria(),
                p.getPrecioUnitario(),
                p.getStockDisponible()
        );
    }

}