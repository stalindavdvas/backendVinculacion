package ec.edu.uce.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "periodo_academico")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PeriodoAcademico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "prac_id")
    private Long id;

    @Column(name = "prac_descripcion", nullable = false, length = 25)
    private String descripcion;

    @Column(name = "prac_estado", nullable = false)
    private Integer estado;
}