package ec.edu.uce.backend.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdministradorColectivoDTO {
    private Long id;
    private Long colectivoSocialId;
    private Long createdBy;
    private Long personaId;
}