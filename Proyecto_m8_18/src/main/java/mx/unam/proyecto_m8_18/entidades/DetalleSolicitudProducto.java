package mx.unam.proyecto_m8_18.entidades;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "solicitud_producto")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"solicitud","producto"})
//@Builder
public class DetalleSolicitudProducto {
    @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_detalle;

    @NotNull
    @Column(nullable = false)
    @Min(value = 1, message = "Debe de ser almenos 1")
    private Integer cantidad;

    /// Relacion N:1 con solicitud -Unidireccional-
    @ManyToOne
    @JoinColumn(name = "id_solicitud")
    @JsonBackReference
    private Solicitud solicitud;

    /// Relacion N:1 con Producto -Unidireccional-
    @ManyToOne
    @JoinColumn(name = "id_producto")
    @JsonBackReference
    private Producto producto;

}
