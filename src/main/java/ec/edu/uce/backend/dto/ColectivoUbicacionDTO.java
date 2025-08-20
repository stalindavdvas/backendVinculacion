package ec.edu.uce.backend.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ColectivoUbicacionDTO {
    private Long id;
    private Long colectivoSocialId;
    private Long ubicacionId;
    private Integer estado;
}