package ec.edu.uce.backend.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProyectoDTO {
    private Long id;
    private Long createdBy;
    private Integer estado;
    private Integer tipoDisciplina;
    private String archivoLevantamientoLineaBase;
    private String archivoAprobacion;
    private String codigo;
    private String nombre;
    private String objetivoGeneral;
    private String objetivoEspecifico;
    private Integer tipoLineaInvestigacion;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Long responsableProyectoId;
    private String detallado;
    private Integer alcanceTerritorial;
    private Integer impactoSocial;
    private Integer impactoCientifico;
    private Integer impactoEconomico;
    private Integer impactoPolitico;
    private Integer impactoAmbiental;
    private Integer impactoOtros;
    private Integer fuenteFinanciamiento;
    private String descripcionActividad;
    private Long fuenteFinanciamientoId;
    private Long parametroCumplimientoId;
    private String codigoCup;
    private String grupoGasto;
    private Integer item;
    private String presupuestoAnio;
    private String archivoPresupuesto;
    private String presupuestoSemestral;
}