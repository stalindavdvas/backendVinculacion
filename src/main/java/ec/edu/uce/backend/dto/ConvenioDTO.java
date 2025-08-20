package ec.edu.uce.backend.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConvenioDTO {
    private Long id;
    private Long createdBy;
    private Long administradorColectivoId;
    private Long representanteColectivoId;
    private Long administradorConvenioId;
    private Long representanteConvenioId;
    private Integer tipo;
    private Integer lineaOperativa;
    private Integer estado;
    private Integer registrante;
    private String nombre;
    private String objeto;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private LocalDate fechaFirma;
    private String numero;
    private Integer alcanceTerritorial;
    private String archivoConvenio;
}