package ec.edu.uce.backend.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioRolDTO {
    private Long id;
    private Long usuarioId;
    private Long rolId;
}