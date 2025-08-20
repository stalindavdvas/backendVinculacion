package ec.edu.uce.backend.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProyectoProgConvDTO {
    private Long id;
    private Integer tipo;
    private Long proyectoId;
    private Long programaId;
    private Long convenioId;
    private Long createdBy;
    private Integer estadoProceso;
    private Long carreraId;
    private Long periodoAcademicoId;
    private String archivoCronograma;
}