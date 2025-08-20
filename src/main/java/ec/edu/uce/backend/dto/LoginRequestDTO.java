package ec.edu.uce.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequestDTO {

    @NotBlank(message = "El nick es requerido")
    @Size(min = 3, max = 30, message = "El nick debe tener entre 3 y 30 caracteres")
    private String nick;

    @NotBlank(message = "La contraseña es requerida")
    @Size(min = 6, max = 64, message = "La contraseña debe tener entre 6 y 64 caracteres")
    private String password;
}