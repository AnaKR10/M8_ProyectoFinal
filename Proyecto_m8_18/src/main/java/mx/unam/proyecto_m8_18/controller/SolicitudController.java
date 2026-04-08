package mx.unam.proyecto_m8_18.controller;

import jakarta.validation.Valid;
import mx.unam.proyecto_m8_18.dtos.SolicitudDTO;
import mx.unam.proyecto_m8_18.servicio.Solicitud.SolicitudDtoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v2/solicitud")
public class SolicitudController {
    @Autowired
    private SolicitudDtoService solicitudDtoService;

    @GetMapping("/")
    public ResponseEntity<List<SolicitudDTO>> getSolicitud() {
        return ResponseEntity
                .ok(solicitudDtoService.getSolicitudes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SolicitudDTO> getSolicitudId(
            @PathVariable Long id) {
        return ResponseEntity
                .ok(solicitudDtoService.getSolicitud(id));
    }

    @PostMapping("/")
    public ResponseEntity<SolicitudDTO> createSolicitud(
            @Valid @RequestBody SolicitudDTO solicitudDto) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(solicitudDtoService.createSolicitud(solicitudDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SolicitudDTO> updateSolicitud(
            @PathVariable Long id,
            @RequestBody SolicitudDTO solicitudDTO) {
        return ResponseEntity
                .ok(solicitudDtoService.updateSolicitud(id, solicitudDTO));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<SolicitudDTO> deleteSolicitud(
            @PathVariable Long id) {
        return ResponseEntity
                .ok(solicitudDtoService.deleteSolicitud(id));
    }
}
