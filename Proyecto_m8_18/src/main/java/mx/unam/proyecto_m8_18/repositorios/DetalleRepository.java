package mx.unam.proyecto_m8_18.repositorios;

import mx.unam.proyecto_m8_18.entidades.DetalleSolicitudProducto;
import mx.unam.proyecto_m8_18.entidades.Solicitud;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetalleRepository extends JpaRepository<DetalleSolicitudProducto, Long> {
}
