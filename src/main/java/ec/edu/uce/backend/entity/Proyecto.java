package ec.edu.uce.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "proyecto")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Proyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pry_id")
    private Long id;

    @Column(name = "created_by", nullable = false)
    private Long createdBy;

    @Column(name = "pry_estado", nullable = false)
    private Integer estado;

    @Column(name = "pry_tipo_disciplina", nullable = false)
    private Integer tipoDisciplina;

    @Column(name = "pry_archivo_levantamiento_linea_base", length = 256)
    private String archivoLevantamientoLineaBase;

    @Column(name = "pry_archivo_aprobacion", length = 256)
    private String archivoAprobacion;

    @Column(name = "pry_codigo", nullable = false, length = 128)
    private String codigo;

    @Column(name = "pry_nombre", nullable = false, length = 128)
    private String nombre;

    @Column(name = "pry_objetivo_general", nullable = false, length = 128)
    private String objetivoGeneral;

    @Column(name = "pry_objetivo_especifico", length = 500)
    private String objetivoEspecifico;

    @Column(name = "pry_tipo_linea_investigacion", nullable = false)
    private Integer tipoLineaInvestigacion;

    @Column(name = "pry_fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "pry_fecha_fin", nullable = false)
    private LocalDate fechaFin;

    @Column(name = "rppr_id")
    private Long responsableProyectoId;

    @Column(name = "pry_detallado", length = 255)
    private String detallado;

    @Column(name = "pry_alcance_territorial", nullable = false)
    private Integer alcanceTerritorial;

    @Column(name = "pry_impacto_social")
    private Integer impactoSocial;

    @Column(name = "pry_impacto_cientifico")
    private Integer impactoCientifico;

    @Column(name = "pry_impacto_economico")
    private Integer impactoEconomico;

    @Column(name = "pry_impacto_politico")
    private Integer impactoPolitico;

    @Column(name = "pry_impacto_ambiental")
    private Integer impactoAmbiental;

    @Column(name = "pry_impacto_otros")
    private Integer impactoOtros;

    @Column(name = "pry_fuente_financiamiento")
    private Integer fuenteFinanciamiento;

    @Column(name = "pry_descripcion_actividad", length = 500)
    private String descripcionActividad;

    @Column(name = "fnfn_id")
    private Long fuenteFinanciamientoId;

    @Column(name = "prcm_id")
    private Long parametroCumplimientoId;

    @Column(name = "pry_codigo_cup", length = 32)
    private String codigoCup;

    @Column(name = "pry_grupo_gasto", length = 32)
    private String grupoGasto;

    @Column(name = "pry_item")
    private Integer item;

    @Column(name = "pry_presupuesto_anio", length = 32)
    private String presupuestoAnio;

    @Column(name = "pry_archivo_presupuesto", length = 256)
    private String archivoPresupuesto;

    @Column(name = "pry_presupuesto_semestral", length = 32)
    private String presupuestoSemestral;
}