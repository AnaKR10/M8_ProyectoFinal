package mx.unam.proyecto_m8_18.entidades;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "solicitud")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "solicitudesP")
//@Builder
public class Solicitud {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_solicitud;

    @NotNull
    private LocalDate fecha;

    @NotNull
    @Column(nullable = false)
    private Boolean urgente = false;

    @NotNull
    @Column(nullable = false)
    private Boolean preparado = false;

    @NotNull
    @Column(nullable = false)
    private Boolean entregada = false;

    /// Relacion de N:1 con Trbajdor -Bidireccional-
    @ManyToOne
    @JoinColumn(name = "id_trabajador")
    @JsonBackReference
    private Trabajador trabajador;

    /// Relacion con 1:N de este lado (N:N) con Producto
    @OneToMany(mappedBy = "solicitud",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true)
    @JsonManagedReference
    private Set<DetalleSolicitudProducto> solicitudesP = new HashSet<>();

}
