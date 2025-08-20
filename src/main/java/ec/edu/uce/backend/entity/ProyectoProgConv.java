package ec.edu.uce.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "proyecto_prog_conv")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProyectoProgConv {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "prpc_id")
    private Long id;

    @Column(name = "prypr_tipo", nullable = false)
    private Integer tipo;

    @Column(name = "pry_id")
    private Long proyectoId;

    @Column(name = "prg_id")
    private Long programaId;

    @Column(name = "cnv_id")
    private Long convenioId;

    @Column(name = "created_by", nullable = false)
    private Long createdBy;

    @Column(name = "prpc_estado_proceso", nullable = false)
    private Integer estadoProceso;

    @Column(name = "crr_id")
    private Long carreraId;

    @Column(name = "prac_id")
    private Long periodoAcademicoId;

    @Column(name = "prpc_archivo_cronograma", length = 256)
    private String archivoCronograma;
}