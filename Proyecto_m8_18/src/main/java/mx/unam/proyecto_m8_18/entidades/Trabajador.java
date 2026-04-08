package mx.unam.proyecto_m8_18.entidades;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "trabajador")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "solicitudes")
//@Builder
public class Trabajador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_trabajador;

    @Column(nullable = false, length = 100)
    @Size(min = 2, message = "Debe tener al menos 2 caracteres")
    private String nombre;

    @Column(nullable = false, length = 150)
    @Size(min = 5, message = "Debe tener al menos 2 caracteres")
    private String ap_paterno;

    @Column(nullable = false, length = 150)
    @Size(min = 5, message = "Debe tener al menos 2 caracteres")
    private String ap_materno;

    @Column(nullable = false, length = 50)
    private String turno;

    @Column(nullable = false, length = 20)
    @Size(min = 2, message = "Debe tener al menos 2 caracteres")
    private String area;

    @Column(nullable = false, length = 200)
    @Email(message = "Debe de ser un correo valido")
    private String correo;

    @Column(nullable = false, length = 100)
    @Size(min = 8, message = "No debe ser menos de 8 caracteres")
    private String contrasena;

    /// Relacion con 1:N con Solicitud  -Bidireccional-
    @OneToMany(mappedBy = "trabajador",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true)
    @JsonManagedReference
    private List<Solicitud> solicitudes = new ArrayList<>();


}
