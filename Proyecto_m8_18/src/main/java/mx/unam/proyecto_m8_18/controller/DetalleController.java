package mx.unam.proyecto_m8_18.controller;

import jakarta.validation.Valid;
import mx.unam.proyecto_m8_18.dtos.DetalleSolicitudProduductoDTO;
import mx.unam.proyecto_m8_18.servicio.Detalle.DetalleDtoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v2/detalles")
public class DetalleController {
    @Autowired
    private DetalleDtoService detallesSpDtoService;

    @GetMapping("/")
    public ResponseEntity<List<DetalleSolicitudProduductoDTO>> getDetalle() {
        return ResponseEntity
                .ok(detallesSpDtoService.getDetalleSP());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetalleSolicitudProduductoDTO> getDetalleById
            (@PathVariable Long id) {
        return ResponseEntity
                .ok(detallesSpDtoService.getDetalleSP(id));
    }

    @PostMapping("/")
    public ResponseEntity<DetalleSolicitudProduductoDTO> createDetalle
            (@Valid @RequestBody DetalleSolicitudProduductoDTO detalleSpDto){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(detallesSpDtoService.createDetalleSP(detalleSpDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DetalleSolicitudProduductoDTO> updateDetalle
            (@PathVariable Long id,
             @RequestBody   DetalleSolicitudProduductoDTO detalleSpDto) {
        return ResponseEntity
                .ok(detallesSpDtoService.updateDetalleSP(id, detalleSpDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<DetalleSolicitudProduductoDTO> deleteDetalle
            (@PathVariable Long id) {
        return ResponseEntity
                .ok(detallesSpDtoService.deleteDetalleSP(id));
    }

}
