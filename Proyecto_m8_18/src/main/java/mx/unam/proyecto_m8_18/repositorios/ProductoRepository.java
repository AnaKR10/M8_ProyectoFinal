package mx.unam.proyecto_m8_18.repositorios;

import mx.unam.proyecto_m8_18.entidades.Producto;
import mx.unam.proyecto_m8_18.entidades.Trabajador;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
