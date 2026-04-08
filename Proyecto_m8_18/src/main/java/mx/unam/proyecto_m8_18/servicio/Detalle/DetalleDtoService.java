package mx.unam.proyecto_m8_18.servicio.Detalle;

import mx.unam.proyecto_m8_18.dtos.DetalleSolicitudProduductoDTO;

import java.util.List;

public interface DetalleDtoService {
    //Metodos abstractos de DTO
    public List<DetalleSolicitudProduductoDTO> getDetalleSP();
    public DetalleSolicitudProduductoDTO getDetalleSP(Long id);
    public DetalleSolicitudProduductoDTO createDetalleSP
            (DetalleSolicitudProduductoDTO detalleSP);
    public DetalleSolicitudProduductoDTO updateDetalleSP
            (Long id, DetalleSolicitudProduductoDTO detalleSP);
    DetalleSolicitudProduductoDTO deleteDetalleSP(Long id);
}