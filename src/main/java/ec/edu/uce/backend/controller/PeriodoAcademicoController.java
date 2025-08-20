package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.PeriodoAcademicoDTO;
import ec.edu.uce.backend.service.PeriodoAcademicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/periodos-academicos")
public class PeriodoAcademicoController {

    @Autowired
    private PeriodoAcademicoService periodoAcademicoService;

    @GetMapping
    public ResponseEntity<List<PeriodoAcademicoDTO>> getAllPeriodos() {
        return ResponseEntity.ok(periodoAcademicoService.getAllPeriodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PeriodoAcademicoDTO> getPeriodoById(@PathVariable Long id) {
        PeriodoAcademicoDTO periodo = periodoAcademicoService.getPeriodoById(id);
        return periodo != null ? ResponseEntity.ok(periodo) : ResponseEntity.notFound().build();
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<PeriodoAcademicoDTO>> getPeriodosByEstado(@PathVariable Integer estado) {
        return ResponseEntity.ok(periodoAcademicoService.getPeriodosByEstado(estado));
    }

    @GetMapping("/descripcion/{descripcion}")
    public ResponseEntity<List<PeriodoAcademicoDTO>> getPeriodosByDescripcion(@PathVariable String descripcion) {
        return ResponseEntity.ok(periodoAcademicoService.getPeriodosByDescripcion(descripcion));
    }

    @PostMapping
    public ResponseEntity<PeriodoAcademicoDTO> createPeriodo(@RequestBody PeriodoAcademicoDTO periodoDTO) {
        PeriodoAcademicoDTO created = periodoAcademicoService.createPeriodo(periodoDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PeriodoAcademicoDTO> updatePeriodo(@PathVariable Long id, @RequestBody PeriodoAcademicoDTO periodoDTO) {
        PeriodoAcademicoDTO updated = periodoAcademicoService.updatePeriodo(id, periodoDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePeriodo(@PathVariable Long id) {
        periodoAcademicoService.deletePeriodo(id);
        return ResponseEntity.noContent().build();
    }
}