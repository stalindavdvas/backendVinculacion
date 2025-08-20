package ec.edu.uce.backend.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProgramaDTO {
    private Long id;
    private String nombre;
    private Long createdBy;
    private Long coordinadorDocenteId;
    private Integer estado;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String objetivoGeneral;
    private String objetivoEspecifico;
    private String beneficiariosDirectos;
    private String beneficiariosIndirectos;
    private Integer alcanceTerritorial;
    private String presupuestoAnual;
    private String presupuestoPeriodo;
}