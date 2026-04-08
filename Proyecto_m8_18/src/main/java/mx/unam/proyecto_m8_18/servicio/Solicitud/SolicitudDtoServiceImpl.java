package mx.unam.proyecto_m8_18.servicio.Solicitud;

import mx.unam.proyecto_m8_18.dtos.SolicitudDTO;

import mx.unam.proyecto_m8_18.entidades.Solicitud;
import mx.unam.proyecto_m8_18.entidades.Trabajador;

import mx.unam.proyecto_m8_18.repositorios.SolicitudRepository;
import mx.unam.proyecto_m8_18.repositorios.TrabajadorRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SolicitudDtoServiceImpl implements SolicitudDtoService {

    @Autowired
    private SolicitudRepository solicitudRepository;
    @Autowired
    private TrabajadorRepository trabajadorRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public List<SolicitudDTO> getSolicitudes() {
//        return solicitudRepository.findAll()
//                .stream()
//                .map(this::entityToDto)
//                .toList();
        return solicitudRepository.findAll()
                .stream()
                .map(this::maptoDto)
                .toList();
    }

    @Override
    public SolicitudDTO getSolicitud(Long id) {
//        return entityToDto(solicitudRepository
//                .findById(id)
//                .orElseThrow(() -> new RuntimeException("Solicitud no encontrada")));
        return solicitudRepository.findById(id)
                .map(this::maptoDto)
                .orElseThrow(() -> new RuntimeException
                        ("Solicitud no encontrada con el id " + id));
    }

    @Override
    public SolicitudDTO createSolicitud(SolicitudDTO solicitudDto) {
//        Solicitud solicitud = modelMapper.map(solicitudDto, Solicitud.class);
//        Solicitud nueva = solicitudRepository.save(solicitud);
//        return entityToDto(nueva);
        Solicitud solicitud = maptoEntity(solicitudDto);
        Solicitud nuevasolicitud = solicitudRepository.save(solicitud);
        return maptoDto(nuevasolicitud);
    }

    @Override
    public SolicitudDTO updateSolicitud(Long id, SolicitudDTO solicitudDto) {
//        Solicitud solicitud = solicitudRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Solicitud no encontrada"));
//        solicitudDto.setId_solicitud(solicitud.getId_solicitud());
//        updateSolicitudDto(solicitud, solicitudDto);
//        solicitudRepository.save(solicitud);
//        return entityToDto(solicitud);
        Solicitud solicitud = solicitudRepository.findById(id)
                .orElseThrow(() -> new RuntimeException
                        ("Solicitud no encontrada con el id " + id));
        solicitudDto.setId_solicitud(solicitud.getId_solicitud());
        //solicitudDto.setIdTrabajador(id);
        updateSolicitudDto(solicitud , solicitudDto);
        Solicitud actualizada = solicitudRepository.save(solicitud);
        return maptoDto(actualizada);
    }

    @Override
    public SolicitudDTO deleteSolicitud(Long id) {
//        Solicitud solicitudBd = solicitudRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Solicitud no encontrada"));
//        solicitudRepository.delete(solicitudBd);
//        return entityToDto(solicitudBd);
        Solicitud solicitudBd = solicitudRepository.findById(id)
                .orElseThrow(() -> new RuntimeException
                        ("Solicitud no encontrada con el id " + id));
        solicitudRepository.delete(solicitudBd);
        return maptoDto(solicitudBd);
    }

    /// Metodoa que facilitan el uso de model mapper
    //Recive un objeto DTO y da un entity
    private SolicitudDTO entityToDto(Solicitud solicitud) {
        //Definicion de clase hacia donde se va a convertir
        SolicitudDTO solicitudDTO = modelMapper.map(solicitud, SolicitudDTO.class);
        return solicitudDTO;
    }

    //Recive DTO da Entity
    private Solicitud dtoToEntity(SolicitudDTO solicitudDTO) {
        return modelMapper.map(solicitudDTO, Solicitud.class);
    }

    private void updateSolicitudDto(Solicitud solicitud, SolicitudDTO solicitudDTO) {
        modelMapper.map(solicitudDTO, solicitud);
    }

    /// Mapper
    //Convercion mapper a DTO
    private SolicitudDTO maptoDto(Solicitud solicitud) {
        return modelMapper.map(solicitud, SolicitudDTO.class);
    }

    //Convercion DTO a mapper
    // del id del JSON trae
    private Solicitud maptoEntity(SolicitudDTO solicitudDTO) {
        Trabajador trabajador = trabajadorRepository
                .findById(solicitudDTO
                        .getIdTrabajador()).get();

        Solicitud solicitud = modelMapper.map
                (solicitudDTO, Solicitud.class);
        solicitud.setTrabajador(trabajador);
        return solicitud;
    }
}
