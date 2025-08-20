package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.JwtResponseDTO;
import ec.edu.uce.backend.dto.LoginRequestDTO;
import ec.edu.uce.backend.dto.MessageResponseDTO;
import ec.edu.uce.backend.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    AuthService authService;

    @PostMapping("/signin")
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequestDTO loginRequest) {
        try {
            JwtResponseDTO jwtResponse = authService.authenticateUser(loginRequest);
            return ResponseEntity.ok(jwtResponse);
        } catch (BadCredentialsException e) {
            return ResponseEntity.badRequest().body(new MessageResponseDTO("Credenciales inválidas"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new MessageResponseDTO("Error en la autenticación: " + e.getMessage()));
        }
    }

    @PostMapping("/validate-token")
    public ResponseEntity<?> validateToken(@RequestHeader("Authorization") String token) {
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
        }

        boolean isValid = authService.validateToken(token);
        if (isValid) {
            return ResponseEntity.ok(new MessageResponseDTO("Token válido"));
        } else {
            return ResponseEntity.badRequest().body(new MessageResponseDTO("Token inválido"));
        }
    }
}