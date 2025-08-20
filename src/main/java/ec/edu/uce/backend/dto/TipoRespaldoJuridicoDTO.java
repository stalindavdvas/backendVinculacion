package ec.edu.uce.backend.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TipoRespaldoJuridicoDTO {
    private Long id;
    private String descripcion;
}