package ec.edu.uce.backend.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ImpactoDTO {
    private Long id;
    private String descripcion;
    private Integer tipo;
}