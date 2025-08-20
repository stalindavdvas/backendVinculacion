package ec.edu.uce.backend.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CoordinadorDocenteDTO {
    private Long id;
    private Long personaId;
    private Long carreraId;
}