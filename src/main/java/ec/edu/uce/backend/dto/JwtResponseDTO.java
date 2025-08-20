package ec.edu.uce.backend.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JwtResponseDTO {
    private Long id;
    private String token;
    private LocalDateTime loginTime;
    private String fullName;
    private String email;
    private List<String> roles;
    private String username;
}