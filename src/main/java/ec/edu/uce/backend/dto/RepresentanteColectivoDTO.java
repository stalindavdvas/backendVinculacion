package ec.edu.uce.backend.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RepresentanteColectivoDTO {
    private Long id;
    private Long colectivoSocialId;
    private Long createdBy;
    private Long personaId;
    private Integer estado;
}