package mx.unam.proyecto_m8_18.servicio.Trabajador;

import mx.unam.proyecto_m8_18.dtos.TrabajadorDTO;
import mx.unam.proyecto_m8_18.entidades.Trabajador;
import mx.unam.proyecto_m8_18.repositorios.TrabajadorRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrabajadorDtoServiceImpl implements TrabajadorDtoService {

    @Autowired
    private TrabajadorRepository trabajadorRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public List<TrabajadorDTO> getTrabajadores() {
        return trabajadorRepository.findAll()
                .stream()
                .map(this::entityToDto)
                .toList();
    }

    @Override
    public TrabajadorDTO getTrabajador(Long id) {
        return entityToDto(trabajadorRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("Trabajador no encontrado")));
    }

    @Override
    public TrabajadorDTO createTrabajador(TrabajadorDTO trabajadorDTO) {
        Trabajador trabajador = modelMapper.map(trabajadorDTO, Trabajador.class);
        Trabajador nuevo =  trabajadorRepository.save(trabajador);
        return entityToDto(nuevo);
    }

    @Override
    public TrabajadorDTO updateTrabajador(Long id, TrabajadorDTO trabajadorDTO) {
        Trabajador trabajador = trabajadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trabajador no encontrado"));
        trabajadorDTO.setId_trabajador(trabajador.getId_trabajador());
        updateTrabajadorDto(trabajador, trabajadorDTO );
        trabajadorRepository.save(trabajador);
        return entityToDto(trabajador);
    }

    @Override
    public TrabajadorDTO deleteTrabajador(Long id) {
        Trabajador trabajadorBD = trabajadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trabajador no encontrado"));
        trabajadorRepository.delete(trabajadorBD);
        return entityToDto(trabajadorBD);
    }


    /// Metodoa que facilitan el uso de model mapper
    //Recive un objeto DTO y da un entity
    private TrabajadorDTO entityToDto(Trabajador trabajador) {
        //Definicion de clase hacia donde se va a convertir
        TrabajadorDTO trabajadorDTO = modelMapper.map(trabajador, TrabajadorDTO.class);
        return trabajadorDTO;
    }

    //Recive DTO da Entity
    private Trabajador dtoToEntity(TrabajadorDTO trabajadorDTO) {
        return modelMapper.map(trabajadorDTO, Trabajador.class);
    }

    private void updateTrabajadorDto(Trabajador trabajador, TrabajadorDTO trabajadorDTO) {
        modelMapper.map(trabajadorDTO, trabajador);
    }
}
