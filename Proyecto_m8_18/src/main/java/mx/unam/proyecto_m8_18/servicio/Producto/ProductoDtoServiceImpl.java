package mx.unam.proyecto_m8_18.servicio.Producto;

import mx.unam.proyecto_m8_18.dtos.ProductoDTO;
import mx.unam.proyecto_m8_18.entidades.Producto;
import mx.unam.proyecto_m8_18.repositorios.ProductoRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoDtoServiceImpl implements ProductoDtoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public List<ProductoDTO> getProductos() {
        return productoRepository.findAll()
                .stream()
                .map(this::entityToDto)
                .toList();
    }

    @Override
    public ProductoDTO getProducto(Long id) {
        return entityToDto(productoRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado")));
    }

    @Override
    public ProductoDTO createProducto(ProductoDTO productoDTO) {
        Producto producto = modelMapper.map(productoDTO, Producto.class);
        Producto nuevoProducto = productoRepository.save(producto);
        return entityToDto(nuevoProducto);
    }

    @Override
    public ProductoDTO updateProducto(Long id, ProductoDTO productoDto) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        productoDto.setId_producto(producto.getId_producto());
        updateProductoDto(producto, productoDto);
        productoRepository.save(producto);
        return entityToDto(producto);
    }

    @Override
    public ProductoDTO deleteProducto(Long id) {
        Producto productoBD = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        productoRepository.delete(productoBD);
        return entityToDto(productoBD);
    }

    /// Metodoa que facilitan el uso de model mapper
    //Recive un objeto DTO y da un entity
    private ProductoDTO entityToDto(Producto producto) {
        //Definicion de clase hacia donde se va a convertir
        ProductoDTO productoDTO = modelMapper.map(producto, ProductoDTO.class);
        return productoDTO;
    }

    //Recive DTO da Entity
    private Producto dtoToEntity(ProductoDTO productoDTO) {
        return modelMapper.map(productoDTO, Producto.class);
    }

    private void updateProductoDto(Producto producto, ProductoDTO productoDTO) {
        modelMapper.map(productoDTO, producto);
    }
}
