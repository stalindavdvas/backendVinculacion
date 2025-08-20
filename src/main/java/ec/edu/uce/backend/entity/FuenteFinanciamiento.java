package ec.edu.uce.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "fuente_financiamiento")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FuenteFinanciamiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "fnfn_id")
    private Long id;

    @Column(name = "fnfn_descripcion", nullable = false, length = 25)
    private String descripcion;
}