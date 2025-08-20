package ec.edu.uce.backend.dto;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonaDTO {
    private Long id;
    private Integer tipoIdentificacion;
    private String identificacion;
    private String primerApellido;
    private String segundoApellido;
    private String nombres;
    private String mailPersonal;
    private String mailInstitucional;
    private String telefono;
    private String celular;
    private String otroCelular;
    private String cargo;
}