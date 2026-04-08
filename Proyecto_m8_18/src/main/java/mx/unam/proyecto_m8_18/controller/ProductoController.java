package mx.unam.proyecto_m8_18.controller;

import jakarta.validation.Valid;
import mx.unam.proyecto_m8_18.dtos.ProductoDTO;
import mx.unam.proyecto_m8_18.servicio.Producto.ProductoDtoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v2/producto")
public class ProductoController {
    @Autowired
    private ProductoDtoService productoDtoService;

    @GetMapping("/")
    public ResponseEntity<List<ProductoDTO>> findAll() {
        return ResponseEntity
                .ok(productoDtoService.getProductos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoDTO> findById(
            @PathVariable Long id) {
        return ResponseEntity
                .ok(productoDtoService.getProducto(id));
    }

    @PostMapping("/")
    public ResponseEntity<ProductoDTO> createProducto(
            @Valid @RequestBody ProductoDTO producto) {
        return ResponseEntity
                .ok(productoDtoService.createProducto(producto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoDTO> updateProducto(
            @PathVariable Long id,
            @RequestBody ProductoDTO productoDto) {
        return ResponseEntity
                .ok(productoDtoService.updateProducto(id, productoDto));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ProductoDTO> deleteProducto(
            @PathVariable Long id) {
        return ResponseEntity
                .ok(productoDtoService.deleteProducto(id));
    }
}
