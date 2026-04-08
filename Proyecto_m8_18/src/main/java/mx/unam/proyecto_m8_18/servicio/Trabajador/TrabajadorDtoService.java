package mx.unam.proyecto_m8_18.servicio.Trabajador;

import mx.unam.proyecto_m8_18.dtos.TrabajadorDTO;

import java.util.List;

public interface TrabajadorDtoService {
    //Metodos abstractos de DTO
    List<TrabajadorDTO> getTrabajadores();
    TrabajadorDTO getTrabajador(Long id);
    TrabajadorDTO createTrabajador(TrabajadorDTO alumno);
    TrabajadorDTO updateTrabajador(Long id, TrabajadorDTO alumno);
    TrabajadorDTO deleteTrabajador(Long id);
}
