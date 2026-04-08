package mx.unam.proyecto_m8_18.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class TrabajadorDTO {
    private Long id_trabajador;

    @NotNull(message = "No puede quedar nulo")
    @NotBlank(message = "No puede ser cadena vacia")
    private String nombre;

    @NotNull(message = "No puede quedar nulo")
    @NotBlank(message = "No puede estar cadena vacia")
    private String ap_paterno;

    @NotNull(message = "No puede quedar nulo")
    @NotBlank(message = "No puede estar cadena vacia")
    private String ap_materno;

    @NotNull(message = "No puede quedar nulo")
    @NotBlank(message = "No puede estar cadena vacia")
    private String turno;

    @NotNull(message = "Nopuede quedar nulo")
    @NotBlank(message = "No puede ser cadena vacia")
    private String area;

    @Email
    @NotNull(message = "Nopuede quedar nulo")
    @NotBlank(message = "No puede ser cadena vacia")
    private String correo;

    @NotNull(message = "Nopuede quedar nulo")
    @NotBlank(message = "No puede ser cadena vacia")
    private String contrasena;
}
