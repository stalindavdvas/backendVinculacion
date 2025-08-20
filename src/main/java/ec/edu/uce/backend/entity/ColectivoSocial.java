package ec.edu.uce.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "colectivo_social")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ColectivoSocial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "clsc_id")
    private Long id;

    @Column(name = "clsc_nombre", nullable = false, length = 128)
    private String nombre;

    @Column(name = "create_by", nullable = false)
    private Long createdBy;

    @Column(name = "clsc_tipo", nullable = false)
    private Integer tipo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tprj_id")
    private TipoRespaldoJuridico tipoRespaldoJuridico;

    @Column(name = "clsc_archivo_respaldo_juridico", length = 256)
    private String archivoRespaldoJuridico;

    @Column(name = "ubc_id", nullable = false)
    private Long ubicacionId;

    @Column(name = "clsc_telfono", length = 10)
    private String telefono;

    @Column(name = "clsc_celular", length = 10)
    private String celular;

    @Column(name = "clc_estado")
    private Integer estado;
}