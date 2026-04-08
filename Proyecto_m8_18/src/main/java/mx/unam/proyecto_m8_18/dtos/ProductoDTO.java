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
public class ProductoDTO {
    private Long id_producto;

    @NotNull(message = "No puede quedar nulo")
    @NotBlank(message = "No puede ser cadena vacia")
    private String nombre;

    private String imagen;

    @NotNull(message = "No puede quedar nulo")
    @NotBlank(message = "No puede ser cadena vacia")
    private String empresa;

    @NotNull(message = "No puede quedar nulo")
    @Positive(message = "El stock debe de ser positivo")
    private Integer stock;

}
