package ec.edu.uce.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "impacto")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Impacto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "imp_id")
    private Long id;

    @Column(name = "imp_descripcion", nullable = false, length = 25)
    private String descripcion;

    @Column(name = "imp_tipo", nullable = false)
    private Integer tipo;
}