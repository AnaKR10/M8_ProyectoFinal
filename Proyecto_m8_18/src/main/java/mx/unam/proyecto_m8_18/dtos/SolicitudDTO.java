package mx.unam.proyecto_m8_18.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SolicitudDTO {
    private Long id_solicitud;

    //@NotNull(message = "No puede quedar nulo")
    private Long idTrabajador;

    @NotNull(message = "No puede quedar nulo")
    private LocalDate fecha;

    @NotNull(message = "No puede quedar nulo")
    private Boolean urgente;

    @NotNull(message = "No puede quedar nulo")
    private Boolean preparado;

    @NotNull(message = "No puede quedar nulo")
    private Boolean entregada;


}
