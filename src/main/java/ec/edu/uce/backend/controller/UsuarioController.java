package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.UsuarioDTO;
import ec.edu.uce.backend.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;
    @Autowired
    private PasswordEncoder passwordEncoder; // Inyectamos PasswordEncoder

    @GetMapping
    public ResponseEntity<List<UsuarioDTO>> getAllUsuarios() {
        return ResponseEntity.ok(usuarioService.getAllUsuarios());
    }
    @GetMapping("/con-persona")
    public ResponseEntity<List<UsuarioDTO>> getAllUsuariosConPersona() {
        return ResponseEntity.ok(usuarioService.getAllUsuariosConPersona());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDTO> getUsuarioById(@PathVariable Long id) {
        UsuarioDTO usuario = usuarioService.getUsuarioById(id);
        return usuario != null ? ResponseEntity.ok(usuario) : ResponseEntity.notFound().build();
    }
    @GetMapping("/{id}/con-persona")
    public ResponseEntity<UsuarioDTO> getUsuarioByIdConPersona(@PathVariable Long id) {
        UsuarioDTO usuario = usuarioService.getUsuarioByIdConPersona(id);
        return usuario != null ? ResponseEntity.ok(usuario) : ResponseEntity.notFound().build();
    }

    @GetMapping("/nick/{nick}")
    public ResponseEntity<UsuarioDTO> getUsuarioByNick(@PathVariable String nick) {
        UsuarioDTO usuario = usuarioService.getUsuarioByNick(nick);
        return usuario != null ? ResponseEntity.ok(usuario) : ResponseEntity.notFound().build();
    }
    // Nuevo endpoint para obtener usuario por nick con información de persona
    @GetMapping("/nick/{nick}/con-persona")
    public ResponseEntity<UsuarioDTO> getUsuarioByNickConPersona(@PathVariable String nick) {
        UsuarioDTO usuario = usuarioService.getUsuarioByNickConPersona(nick);
        return usuario != null ? ResponseEntity.ok(usuario) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<UsuarioDTO> createUsuario(@RequestBody UsuarioDTO usuarioDTO) {
        UsuarioDTO created = usuarioService.createUsuario(usuarioDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDTO> updateUsuario(@PathVariable Long id, @RequestBody UsuarioDTO usuarioDTO) {
        UsuarioDTO updated = usuarioService.updateUsuario(id, usuarioDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }
    // Nuevo endpoint para actualizar contraseña de forma segura
    @PutMapping("/{id}/password")
    public ResponseEntity<UsuarioDTO> updateUsuarioPassword(@PathVariable Long id, @RequestBody String newPassword) {
        if (newPassword == null || newPassword.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        UsuarioDTO usuarioDTO = usuarioService.getUsuarioById(id);
        if (usuarioDTO != null) {
            // Encriptar la nueva contraseña
            String encodedPassword = passwordEncoder.encode(newPassword);
            usuarioDTO.setPassword(encodedPassword);

            UsuarioDTO updated = usuarioService.updateUsuario(id, usuarioDTO);
            return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUsuario(@PathVariable Long id) {
        usuarioService.deleteUsuario(id);
        return ResponseEntity.noContent().build();
    }
}