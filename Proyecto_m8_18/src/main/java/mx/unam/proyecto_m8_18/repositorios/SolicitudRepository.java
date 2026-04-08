package mx.unam.proyecto_m8_18.repositorios;

import mx.unam.proyecto_m8_18.entidades.Producto;
import mx.unam.proyecto_m8_18.entidades.Solicitud;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SolicitudRepository extends JpaRepository<Solicitud, Long> {
}
