package cl.duoc.scoutcars.catalogo.controller;

import cl.duoc.scoutcars.catalogo.dto.ProductoRequest;
import cl.duoc.scoutcars.catalogo.model.Producto;
import cl.duoc.scoutcars.catalogo.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/productos")
@RequiredArgsConstructor
@Tag(name = "Productos (Catálogo)", description = "Operaciones CRUD de autos a escala e inventario")
public class ProductoController {

    private final ProductoService productoService;

    @GetMapping
    @Operation(summary = "Listar todos los vehículos del catálogo")
    public ResponseEntity<List<Producto>> listar() {
        return ResponseEntity.ok(productoService.listarTodos());
    }

    @GetMapping("/criticos")
    @Operation(summary = "Listar vehículos con stock crítico")
    public ResponseEntity<List<Producto>> listarCriticos() {
        return ResponseEntity.ok(productoService.listarCriticos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener detalle de un vehículo por ID")
    public ResponseEntity<Producto> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(productoService.obtenerPorId(id));
    }

    @PostMapping
    @Operation(summary = "Crear nuevo vehículo (Solo ADMIN)")
    public ResponseEntity<Producto> crear(@Valid @RequestBody ProductoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productoService.crear(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar vehículo existente (Solo ADMIN)")
    public ResponseEntity<Producto> actualizar(@PathVariable Long id, @Valid @RequestBody ProductoRequest request) {
        return ResponseEntity.ok(productoService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar vehículo del catálogo (Solo ADMIN)")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}