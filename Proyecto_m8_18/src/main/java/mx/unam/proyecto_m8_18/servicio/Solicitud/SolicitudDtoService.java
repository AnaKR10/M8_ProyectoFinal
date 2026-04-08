package mx.unam.proyecto_m8_18.servicio.Solicitud;



import mx.unam.proyecto_m8_18.dtos.SolicitudDTO;

import java.util.List;

public interface SolicitudDtoService {
    //Metodos abstractos de DTO
    public List<SolicitudDTO> getSolicitudes();
    public SolicitudDTO getSolicitud(Long id);
    public SolicitudDTO createSolicitud(SolicitudDTO solicitud);
    public SolicitudDTO updateSolicitud(Long id, SolicitudDTO solicitud);
    SolicitudDTO deleteSolicitud(Long idSolicitud);
}
