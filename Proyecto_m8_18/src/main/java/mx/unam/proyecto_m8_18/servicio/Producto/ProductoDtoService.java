package mx.unam.proyecto_m8_18.servicio.Producto;

import mx.unam.proyecto_m8_18.dtos.ProductoDTO;

import java.util.List;

public interface ProductoDtoService {
    //Metodos abstractos de DTO
    List<ProductoDTO> getProductos();
    ProductoDTO getProducto(Long id);
    ProductoDTO createProducto(ProductoDTO producto);
    ProductoDTO updateProducto(Long id, ProductoDTO producto);
    ProductoDTO deleteProducto(Long id);
}
