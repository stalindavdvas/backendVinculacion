package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.ProgramaDTO;
import ec.edu.uce.backend.service.ProgramaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/programas")
public class ProgramaController {

    @Autowired
    private ProgramaService programaService;

    @GetMapping
    public ResponseEntity<List<ProgramaDTO>> getAllProgramas() {
        return ResponseEntity.ok(programaService.getAllProgramas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProgramaDTO> getProgramaById(@PathVariable Long id) {
        ProgramaDTO programa = programaService.getProgramaById(id);
        return programa != null ? ResponseEntity.ok(programa) : ResponseEntity.notFound().build();
    }

    @GetMapping("/created-by/{createdBy}")
    public ResponseEntity<List<ProgramaDTO>> getProgramasByCreatedBy(@PathVariable Long createdBy) {
        return ResponseEntity.ok(programaService.getProgramasByCreatedBy(createdBy));
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<ProgramaDTO>> getProgramasByEstado(@PathVariable Integer estado) {
        return ResponseEntity.ok(programaService.getProgramasByEstado(estado));
    }

    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<List<ProgramaDTO>> getProgramasByNombre(@PathVariable String nombre) {
        return ResponseEntity.ok(programaService.getProgramasByNombre(nombre));
    }

    @GetMapping("/coordinador/{coordinadorDocenteId}")
    public ResponseEntity<List<ProgramaDTO>> getProgramasByCoordinadorDocenteId(@PathVariable Long coordinadorDocenteId) {
        return ResponseEntity.ok(programaService.getProgramasByCoordinadorDocenteId(coordinadorDocenteId));
    }

    @PostMapping
    public ResponseEntity<ProgramaDTO> createPrograma(@RequestBody ProgramaDTO programaDTO) {
        ProgramaDTO created = programaService.createPrograma(programaDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProgramaDTO> updatePrograma(@PathVariable Long id, @RequestBody ProgramaDTO programaDTO) {
        ProgramaDTO updated = programaService.updatePrograma(id, programaDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePrograma(@PathVariable Long id) {
        programaService.deletePrograma(id);
        return ResponseEntity.noContent().build();
    }
}