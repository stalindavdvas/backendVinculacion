package ec.edu.uce.backend.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDTO {
    private Long id;
    private Long personaId;
    private String identificacion;
    private String nick;
    private String password;
    private LocalDate fechaCreacion;
    private LocalDate fechaCaducidad;
    private LocalDate fechaCadPass;
    private Integer estado;
    private Integer estadoSesion;
    private Integer activeDirectory;
    private Integer tiempoSesion;
    private String estadoObservacion;
    private String createdBy;

    // Campos adicionales de persona
    private String nombresCompletos;
    private String mailInstitucional;
    private String celular;
    private String cargo;
    private String telefono;
    private String otroCelular;
    private String mailPersonal;
}