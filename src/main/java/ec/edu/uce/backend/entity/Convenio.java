package ec.edu.uce.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "convenio")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Convenio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cnv_id")
    private Long id;

    @Column(name = "created_by", nullable = false)
    private Long createdBy;

    @Column(name = "adcl_id")
    private Long administradorColectivoId;

    @Column(name = "rpcl_id")
    private Long representanteColectivoId;

    @Column(name = "adcn_id")
    private Long administradorConvenioId;

    @Column(name = "rpcn_id")
    private Long representanteConvenioId;

    @Column(name = "cnv_tipo", nullable = false)
    private Integer tipo;

    @Column(name = "cnv_linea_operativa", nullable = false)
    private Integer lineaOperativa;

    @Column(name = "cnv_estado", nullable = false)
    private Integer estado;

    @Column(name = "cnv_registrante", nullable = false)
    private Integer registrante;

    @Column(name = "cnv_nombre", nullable = false, length = 255)
    private String nombre;

    @Column(name = "cnv_objeto", nullable = false, length = 512)
    private String objeto;

    @Column(name = "cnv_fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "cnv_fecha_fin", nullable = false)
    private LocalDate fechaFin;

    @Column(name = "cnv_fecha_firma", nullable = false)
    private LocalDate fechaFirma;

    @Column(name = "cnv_numero", nullable = false, length = 32)
    private String numero;

    @Column(name = "cnv_alcance_territorial", nullable = false)
    private Integer alcanceTerritorial;

    @Column(name = "cnv_archivo_convenio", length = 256)
    private String archivoConvenio;
}