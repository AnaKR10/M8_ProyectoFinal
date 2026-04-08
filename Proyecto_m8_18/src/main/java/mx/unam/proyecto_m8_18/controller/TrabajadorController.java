package mx.unam.proyecto_m8_18.controller;

import jakarta.validation.Valid;
import mx.unam.proyecto_m8_18.dtos.TrabajadorDTO;
import mx.unam.proyecto_m8_18.servicio.Trabajador.TrabajadorDtoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v2/trabajador")
public class TrabajadorController {
    @Autowired
    private TrabajadorDtoService trabajadorDtoService;

    @GetMapping("/")
    public ResponseEntity<List<TrabajadorDTO>> findAll() {
        return ResponseEntity
                .ok(trabajadorDtoService.getTrabajadores());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrabajadorDTO> findById(
            @PathVariable Long id) {
        return ResponseEntity
                .ok(trabajadorDtoService.getTrabajador(id));
    }

    @PostMapping("/")
    public ResponseEntity<TrabajadorDTO> createTrabajador(
            @Valid @RequestBody TrabajadorDTO trabajador) {
        return ResponseEntity
                .ok(trabajadorDtoService.createTrabajador(trabajador));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrabajadorDTO> updateTrabajador(
            @PathVariable Long id,
            @RequestBody TrabajadorDTO trabajadorDto) {
        return ResponseEntity
                .ok(trabajadorDtoService.updateTrabajador(id, trabajadorDto));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<TrabajadorDTO> deleteTrabajador(
            @PathVariable Long id) {
        return ResponseEntity
                .ok(trabajadorDtoService.deleteTrabajador(id));
    }
}
