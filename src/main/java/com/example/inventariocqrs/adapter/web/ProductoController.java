package com.example.inventariocqrs.adapter.web;

import com.example.inventariocqrs.command.AgregarProductoCommand;
import com.example.inventariocqrs.command.ActualizarStockCommand;
import com.example.inventariocqrs.command.EliminarProductoCommand;
import com.example.inventariocqrs.command.handler.AgregarProductoHandler;
import com.example.inventariocqrs.command.handler.ActualizarStockHandler;
import com.example.inventariocqrs.command.handler.EliminarProductoHandler;
import com.example.inventariocqrs.query.BuscarProductoQuery;
import com.example.inventariocqrs.query.ListarProductosQuery;
import com.example.inventariocqrs.query.handler.BuscarProductoQueryHandler;
import com.example.inventariocqrs.query.handler.ListarProductosQueryHandler;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/inventario")
public class ProductoController {

    // COMMAND
    private final AgregarProductoHandler agregarHandler;
    private final ActualizarStockHandler stockHandler;
    private final EliminarProductoHandler eliminarHandler;

    // QUERY
    private final BuscarProductoQueryHandler buscarHandler;
    private final ListarProductosQueryHandler listarHandler;

    // 🔥 CONSTRUCTOR COMPLETO (CLAVE)
    public ProductoController(
            AgregarProductoHandler agregarHandler,
            ActualizarStockHandler stockHandler,
            EliminarProductoHandler eliminarHandler,
            BuscarProductoQueryHandler buscarHandler,
            ListarProductosQueryHandler listarHandler
    ) {
        this.agregarHandler = agregarHandler;
        this.stockHandler = stockHandler;
        this.eliminarHandler = eliminarHandler;
        this.buscarHandler = buscarHandler;
        this.listarHandler = listarHandler;
    }

    // ───── COMMAND ─────

    @PostMapping("/productos")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, String> crear(@RequestBody AgregarProductoCommand cmd) {
        var id = agregarHandler.handle(cmd);
        return Map.of("productoId", id.valor());
    }

    @PatchMapping("/productos/{id}/stock")
    public Map<String, String> actualizarStock(
            @PathVariable String id,
            @RequestBody ActualizarStockCommand cmd
    ) {
        String msg = stockHandler.handle(
                new ActualizarStockCommand(id, cmd.delta(), cmd.motivo())
        );
        return Map.of("mensaje", msg);
    }

    @DeleteMapping("/productos/{id}")
    public Map<String, String> eliminar(@PathVariable String id) {
        String msg = eliminarHandler.handle(new EliminarProductoCommand(id));
        return Map.of("mensaje", msg);
    }

    // ───── QUERY ─────

    @GetMapping("/productos")
    public Object listar(@RequestParam(defaultValue = "false") boolean soloDisponibles) {
        return listarHandler.handle(new ListarProductosQuery(soloDisponibles));
    }

    @GetMapping("/productos/{id}")
    public Object buscar(@PathVariable String id) {
        return buscarHandler.handle(new BuscarProductoQuery(id));
    }
}