package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.JwtResponseDTO;
import ec.edu.uce.backend.dto.LoginRequestDTO;

public interface AuthService {
    JwtResponseDTO authenticateUser(LoginRequestDTO loginRequest);
    boolean validateToken(String token);
}