package ec.edu.uce.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tipo_respaldo_juridico")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TipoRespaldoJuridico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tprj_id")
    private Long id;

    @Column(name = "tprj_descripcion", nullable = false, length = 25)
    private String descripcion;
}