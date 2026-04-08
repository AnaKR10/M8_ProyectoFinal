package mx.unam.proyecto_m8_18.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class DetalleSolicitudProduductoDTO {
    private Long id_detalle;

    @Positive(message = "El stock debe de ser positivo")
    @NotNull(message = "No puede quedar nulo")
    private Integer cantidad;

    @NotNull(message = "No puede ser cadena vacia")
    private Long id_solicitud;

    @NotNull(message = "No puede ser cadena vacia")
    private Long id_producto;
}
