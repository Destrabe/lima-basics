package com.example.limabasics.api;

import com.example.limabasics.dto.ProductoDTO;
import com.example.limabasics.entities.Producto;
import com.example.limabasics.services.ProductoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@Validated
public class ApiProductoController {

    private final ProductoService productoService;

    public ApiProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public List<Producto> listarProductos() {
        return productoService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerProductoPorId(
            @PathVariable @Positive(message = "El ID debe ser mayor a 0") Long id) {
        return productoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/categoria/jpa/{categoria}")
    public List<Producto> buscarPorCategoriaJpa(
            @PathVariable @NotBlank(message = "La categoría no puede estar vacía") String categoria) {
        return productoService.buscarPorCategoriaJpa(categoria);
    }

    @GetMapping("/categoria/nativo/{categoria}")
    public List<Producto> buscarPorCategoriaNativo(
            @PathVariable @NotBlank(message = "La categoría no puede estar vacía") String categoria) {
        return productoService.buscarPorCategoriaNativo(categoria);
    }

    @PostMapping
    public ResponseEntity<Producto> crearProducto(@Valid @RequestBody ProductoDTO productoDto) {
        return ResponseEntity.ok(productoService.crear(productoDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizarProducto(
            @PathVariable @Positive(message = "El ID debe ser mayor a 0") Long id,
            @Valid @RequestBody ProductoDTO productoDto) {
        return productoService.actualizar(id, productoDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(
            @PathVariable @Positive(message = "El ID debe ser mayor a 0") Long id) {
        if (productoService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}