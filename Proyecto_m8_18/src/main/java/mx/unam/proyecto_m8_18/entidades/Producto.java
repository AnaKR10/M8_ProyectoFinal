package mx.unam.proyecto_m8_18.entidades;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "producto")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "sProducto")
//@Builder
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_producto;

    @Column(nullable = false, length = 100)
    @Size(min = 2, message = "Debe tener al menos 2 caracteres")
    private String nombre;

    @Column(length = 250)
    private String imagen;

    @Column(nullable = false, length = 200)
    @Size(min = 2, message = "Debe tener al menos 2 caracteres")
    private String empresa;

    @NotNull
    @Column(nullable = false)
    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer stock = 0;

    /// Relacion con 1:N de este lado (N:N) con Solicitud
    @OneToMany(mappedBy = "producto",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true)
    private List<DetalleSolicitudProducto> sProducto;

}
