package ec.edu.uce.backend.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdministradorConvenioDTO {
    private Long id;
    private Long personaId;
}