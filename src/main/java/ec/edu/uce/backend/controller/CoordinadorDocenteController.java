package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.CoordinadorDocenteDTO;
import ec.edu.uce.backend.service.CoordinadorDocenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/coordinadores-docente")
public class CoordinadorDocenteController {

    @Autowired
    private CoordinadorDocenteService coordinadorDocenteService;

    @GetMapping
    public ResponseEntity<List<CoordinadorDocenteDTO>> getAllCoordinadores() {
        return ResponseEntity.ok(coordinadorDocenteService.getAllCoordinadores());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CoordinadorDocenteDTO> getCoordinadorById(@PathVariable Long id) {
        CoordinadorDocenteDTO coordinador = coordinadorDocenteService.getCoordinadorById(id);
        return coordinador != null ? ResponseEntity.ok(coordinador) : ResponseEntity.notFound().build();
    }

    @GetMapping("/persona/{personaId}")
    public ResponseEntity<List<CoordinadorDocenteDTO>> getCoordinadoresByPersonaId(@PathVariable Long personaId) {
        return ResponseEntity.ok(coordinadorDocenteService.getCoordinadoresByPersonaId(personaId));
    }

    @GetMapping("/carrera/{carreraId}")
    public ResponseEntity<List<CoordinadorDocenteDTO>> getCoordinadoresByCarreraId(@PathVariable Long carreraId) {
        return ResponseEntity.ok(coordinadorDocenteService.getCoordinadoresByCarreraId(carreraId));
    }

    @PostMapping
    public ResponseEntity<CoordinadorDocenteDTO> createCoordinador(@RequestBody CoordinadorDocenteDTO coordinadorDTO) {
        CoordinadorDocenteDTO created = coordinadorDocenteService.createCoordinador(coordinadorDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CoordinadorDocenteDTO> updateCoordinador(@PathVariable Long id, @RequestBody CoordinadorDocenteDTO coordinadorDTO) {
        CoordinadorDocenteDTO updated = coordinadorDocenteService.updateCoordinador(id, coordinadorDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCoordinador(@PathVariable Long id) {
        coordinadorDocenteService.deleteCoordinador(id);
        return ResponseEntity.noContent().build();
    }
}