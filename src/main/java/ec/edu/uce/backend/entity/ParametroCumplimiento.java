package ec.edu.uce.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "parametro_cumplimiento")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParametroCumplimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "prcm_id")
    private Long id;

    @Column(name = "prcm_descripcion", nullable = false, length = 32)
    private String descripcion;
}