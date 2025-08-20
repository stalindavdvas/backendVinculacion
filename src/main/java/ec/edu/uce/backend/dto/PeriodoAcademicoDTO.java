package ec.edu.uce.backend.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PeriodoAcademicoDTO {
    private Long id;
    private String descripcion;
    private Integer estado;
}