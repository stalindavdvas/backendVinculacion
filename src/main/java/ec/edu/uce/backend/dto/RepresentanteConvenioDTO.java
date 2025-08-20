package ec.edu.uce.backend.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RepresentanteConvenioDTO {
    private Long id;
    private Long personaId;
}