package mx.unam.proyecto_m8_18.servicio.Detalle;

import mx.unam.proyecto_m8_18.dtos.DetalleSolicitudProduductoDTO;
import mx.unam.proyecto_m8_18.entidades.DetalleSolicitudProducto;
import mx.unam.proyecto_m8_18.entidades.Producto;
import mx.unam.proyecto_m8_18.entidades.Solicitud;
import mx.unam.proyecto_m8_18.repositorios.DetalleRepository;
import mx.unam.proyecto_m8_18.repositorios.ProductoRepository;
import mx.unam.proyecto_m8_18.repositorios.SolicitudRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

@Service
public class DetalleDtoServiceImpl implements DetalleDtoService {
    @Autowired
    private DetalleRepository detalleRepository;
    @Autowired
    private SolicitudRepository solicitudRepository;
    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public List<DetalleSolicitudProduductoDTO> getDetalleSP() {
        return detalleRepository.findAll()
                .stream()
                .map(this::maptoDto)
                .toList();
    }

    @Override
    public DetalleSolicitudProduductoDTO getDetalleSP(Long id) {
        return detalleRepository.findById(id)
                .map(this::maptoDto)
                .orElseThrow(() -> new RuntimeException
                        ("Los detalles de la solicitud-producto no existe"));
    }

    @Override
    public DetalleSolicitudProduductoDTO createDetalleSP(DetalleSolicitudProduductoDTO detalleSpDto) {
        DetalleSolicitudProducto detalleSP = maptoEntity(detalleSpDto);
        DetalleSolicitudProducto nuevo = detalleRepository.save(detalleSP);
        return maptoDto(nuevo);
    }

    @Override
    public DetalleSolicitudProduductoDTO updateDetalleSP
            (Long id, DetalleSolicitudProduductoDTO detalleSpDto) {

        DetalleSolicitudProducto detalleSP = detalleRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException
                        ("Los detalles de la solicitud-productono no existen"));

        detalleSpDto.setCantidad(detalleSP.getCantidad());
        Solicitud solicitud = solicitudRepository
                .findById(detalleSpDto.getId_solicitud()).orElseThrow();
        Producto producto = productoRepository
                .findById(detalleSpDto.getId_producto()).orElseThrow();

        detalleSP.setSolicitud(solicitud);
        detalleSP.setProducto(producto);

        detalleRepository.save(detalleSP);
        return detalleSpDto;

//        detalleSpDto.setId_detalle(detalleSP.getId_detalle());
//        updateDetalleSP(detalleSP, detalleSpDto);
//        DetalleSolicitudProducto actualizado = detalleRepository.save(detalleSP);
//        return maptoDto(actualizado);

    }

    @Override
    public DetalleSolicitudProduductoDTO deleteDetalleSP(Long id) {
        DetalleSolicitudProducto detallesSpBD = detalleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException
                        ("Los de talles de la solicitud-productono no existen"));
        detalleRepository.delete(detallesSpBD);
        return maptoDto(detallesSpBD);
    }

    /// Metodoa que facilitan el uso de model mapper
    //Convercion mapper a DTO
    private DetalleSolicitudProduductoDTO maptoDto
            (DetalleSolicitudProducto detalleSP) {

        DetalleSolicitudProduductoDTO detalleSPDto = modelMapper
                .map(detalleSP, DetalleSolicitudProduductoDTO.class);

        if(detalleSP.getProducto() != null){
            detalleSPDto.setId_producto(detalleSP.getProducto().getId_producto());
        }

        if(detalleSP.getSolicitud() != null){
            detalleSPDto.setId_solicitud(detalleSP.getSolicitud().getId_solicitud());
        }

        //return  modelMapper.map(detalleSP, DetalleSolicitudProduductoDTO.class);
        return detalleSPDto;
    }

    //Convercion DTO a mapper
    // del id del JSON trae
    private DetalleSolicitudProducto maptoEntity
            (DetalleSolicitudProduductoDTO detalleSpDto) {
        Producto producto = productoRepository
                .findById(detalleSpDto.getId_producto()).get();

        Solicitud solicitud = solicitudRepository
                .findById(detalleSpDto.getId_solicitud()).get();

        DetalleSolicitudProducto detalleSP = modelMapper.map
                (detalleSpDto, DetalleSolicitudProducto.class);
        detalleSP.setProducto(producto);
        detalleSP.setSolicitud(solicitud);
        return detalleSP;
    }

    private void updateDetalleSP
            (DetalleSolicitudProducto detalleSP,
             DetalleSolicitudProduductoDTO detalleSpDto) {
        modelMapper.map(detalleSpDto, detalleSP);
    }
}
