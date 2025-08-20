package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.AdministradorColectivoDTO;
import ec.edu.uce.backend.service.AdministradorColectivoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/administradores-colectivo")
public class AdministradorColectivoController {

    @Autowired
    private AdministradorColectivoService administradorColectivoService;

    @GetMapping
    public ResponseEntity<List<AdministradorColectivoDTO>> getAllAdministradores() {
        return ResponseEntity.ok(administradorColectivoService.getAllAdministradores());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdministradorColectivoDTO> getAdministradorById(@PathVariable Long id) {
        AdministradorColectivoDTO administrador = administradorColectivoService.getAdministradorById(id);
        return administrador != null ? ResponseEntity.ok(administrador) : ResponseEntity.notFound().build();
    }

    @GetMapping("/colectivo/{colectivoSocialId}")
    public ResponseEntity<List<AdministradorColectivoDTO>> getAdministradoresByColectivoSocialId(@PathVariable Long colectivoSocialId) {
        return ResponseEntity.ok(administradorColectivoService.getAdministradoresByColectivoSocialId(colectivoSocialId));
    }

    @GetMapping("/created-by/{createdBy}")
    public ResponseEntity<List<AdministradorColectivoDTO>> getAdministradoresByCreatedBy(@PathVariable Long createdBy) {
        return ResponseEntity.ok(administradorColectivoService.getAdministradoresByCreatedBy(createdBy));
    }

    @GetMapping("/persona/{personaId}")
    public ResponseEntity<List<AdministradorColectivoDTO>> getAdministradoresByPersonaId(@PathVariable Long personaId) {
        return ResponseEntity.ok(administradorColectivoService.getAdministradoresByPersonaId(personaId));
    }

    @PostMapping
    public ResponseEntity<AdministradorColectivoDTO> createAdministrador(@RequestBody AdministradorColectivoDTO administradorDTO) {
        AdministradorColectivoDTO created = administradorColectivoService.createAdministrador(administradorDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdministradorColectivoDTO> updateAdministrador(@PathVariable Long id, @RequestBody AdministradorColectivoDTO administradorDTO) {
        AdministradorColectivoDTO updated = administradorColectivoService.updateAdministrador(id, administradorDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAdministrador(@PathVariable Long id) {
        administradorColectivoService.deleteAdministrador(id);
        return ResponseEntity.noContent().build();
    }
}