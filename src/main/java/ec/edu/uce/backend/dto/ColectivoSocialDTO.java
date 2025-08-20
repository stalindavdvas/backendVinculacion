package ec.edu.uce.backend.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ColectivoSocialDTO {
    private Long id;
    private String nombre;
    private Long createdBy;
    private Integer tipo;
    private Long tipoRespaldoJuridicoId;
    private String archivoRespaldoJuridico;
    private Long ubicacionId;
    private String telefono;
    private String celular;
    private Integer estado;
}