package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.AdministradorConvenioDTO;
import ec.edu.uce.backend.service.AdministradorConvenioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/administradores-convenio")
public class AdministradorConvenioController {

    @Autowired
    private AdministradorConvenioService administradorConvenioService;

    @GetMapping
    public ResponseEntity<List<AdministradorConvenioDTO>> getAllAdministradores() {
        return ResponseEntity.ok(administradorConvenioService.getAllAdministradores());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdministradorConvenioDTO> getAdministradorById(@PathVariable Long id) {
        AdministradorConvenioDTO administrador = administradorConvenioService.getAdministradorById(id);
        return administrador != null ? ResponseEntity.ok(administrador) : ResponseEntity.notFound().build();
    }

    @GetMapping("/persona/{personaId}")
    public ResponseEntity<List<AdministradorConvenioDTO>> getAdministradoresByPersonaId(@PathVariable Long personaId) {
        return ResponseEntity.ok(administradorConvenioService.getAdministradoresByPersonaId(personaId));
    }

    @PostMapping
    public ResponseEntity<AdministradorConvenioDTO> createAdministrador(@RequestBody AdministradorConvenioDTO administradorDTO) {
        AdministradorConvenioDTO created = administradorConvenioService.createAdministrador(administradorDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdministradorConvenioDTO> updateAdministrador(@PathVariable Long id, @RequestBody AdministradorConvenioDTO administradorDTO) {
        AdministradorConvenioDTO updated = administradorConvenioService.updateAdministrador(id, administradorDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAdministrador(@PathVariable Long id) {
        administradorConvenioService.deleteAdministrador(id);
        return ResponseEntity.noContent().build();
    }
}