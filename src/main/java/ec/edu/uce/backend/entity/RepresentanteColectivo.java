package ec.edu.uce.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "representante_colectivo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RepresentanteColectivo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rpcl_id")
    private Long id;

    @Column(name = "clcs_id")
    private Long colectivoSocialId;

    @Column(name = "created_by")
    private Long createdBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prs_id")
    private Persona persona;

    @Column(name = "rpcl_estado", nullable = false)
    private Integer estado;
}