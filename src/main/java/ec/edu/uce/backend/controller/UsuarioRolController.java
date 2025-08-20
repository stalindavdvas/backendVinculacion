package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.UsuarioRolDTO;
import ec.edu.uce.backend.service.UsuarioRolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuario-roles")
public class UsuarioRolController {

    @Autowired
    private UsuarioRolService usuarioRolService;

    @GetMapping
    public ResponseEntity<List<UsuarioRolDTO>> getAllUsuarioRoles() {
        return ResponseEntity.ok(usuarioRolService.getAllUsuarioRoles());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioRolDTO> getUsuarioRolById(@PathVariable Long id) {
        UsuarioRolDTO usuarioRol = usuarioRolService.getUsuarioRolById(id);
        return usuarioRol != null ? ResponseEntity.ok(usuarioRol) : ResponseEntity.notFound().build();
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<UsuarioRolDTO>> getUsuarioRolesByUsuarioId(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(usuarioRolService.getUsuarioRolesByUsuarioId(usuarioId));
    }

    @GetMapping("/rol/{rolId}")
    public ResponseEntity<List<UsuarioRolDTO>> getUsuarioRolesByRolId(@PathVariable Long rolId) {
        return ResponseEntity.ok(usuarioRolService.getUsuarioRolesByRolId(rolId));
    }

    @GetMapping("/usuario-completo/{usuarioId}")
    public ResponseEntity<List<UsuarioRolDTO>> getUsuarioRolesByUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(usuarioRolService.getUsuarioRolesByUsuario(usuarioId));
    }

    @PostMapping
    public ResponseEntity<UsuarioRolDTO> createUsuarioRol(@RequestBody UsuarioRolDTO usuarioRolDTO) {
        UsuarioRolDTO created = usuarioRolService.createUsuarioRol(usuarioRolDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioRolDTO> updateUsuarioRol(@PathVariable Long id, @RequestBody UsuarioRolDTO usuarioRolDTO) {
        UsuarioRolDTO updated = usuarioRolService.updateUsuarioRol(id, usuarioRolDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUsuarioRol(@PathVariable Long id) {
        usuarioRolService.deleteUsuarioRol(id);
        return ResponseEntity.noContent().build();
    }
}