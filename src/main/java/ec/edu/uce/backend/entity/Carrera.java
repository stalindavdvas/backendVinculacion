package ec.edu.uce.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "carrera")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Carrera {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "crr_id")
    private Long id;

    @Column(name = "crr_descripcion", nullable = false, length = 128)
    private String descripcion;

    @Column(name = "dpn_id")
    private Long dependenciaId;
}