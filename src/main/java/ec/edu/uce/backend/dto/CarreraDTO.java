package ec.edu.uce.backend.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CarreraDTO {
    private Long id;
    private String descripcion;
    private Long dependenciaId;
}