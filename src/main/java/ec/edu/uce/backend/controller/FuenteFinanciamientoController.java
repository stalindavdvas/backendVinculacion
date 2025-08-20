package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.FuenteFinanciamientoDTO;
import ec.edu.uce.backend.service.FuenteFinanciamientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fuentes-financiamiento")
public class FuenteFinanciamientoController {

    @Autowired
    private FuenteFinanciamientoService fuenteFinanciamientoService;

    @GetMapping
    public ResponseEntity<List<FuenteFinanciamientoDTO>> getAllFuentes() {
        return ResponseEntity.ok(fuenteFinanciamientoService.getAllFuentes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FuenteFinanciamientoDTO> getFuenteById(@PathVariable Long id) {
        FuenteFinanciamientoDTO fuente = fuenteFinanciamientoService.getFuenteById(id);
        return fuente != null ? ResponseEntity.ok(fuente) : ResponseEntity.notFound().build();
    }

    @GetMapping("/descripcion/{descripcion}")
    public ResponseEntity<List<FuenteFinanciamientoDTO>> getFuentesByDescripcion(@PathVariable String descripcion) {
        return ResponseEntity.ok(fuenteFinanciamientoService.getFuentesByDescripcion(descripcion));
    }

    @GetMapping("/buscar/{descripcion}")
    public ResponseEntity<FuenteFinanciamientoDTO> getFuenteByDescripcion(@PathVariable String descripcion) {
        FuenteFinanciamientoDTO fuente = fuenteFinanciamientoService.getFuenteByDescripcion(descripcion);
        return fuente != null ? ResponseEntity.ok(fuente) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<FuenteFinanciamientoDTO> createFuente(@RequestBody FuenteFinanciamientoDTO fuenteDTO) {
        FuenteFinanciamientoDTO created = fuenteFinanciamientoService.createFuente(fuenteDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FuenteFinanciamientoDTO> updateFuente(@PathVariable Long id, @RequestBody FuenteFinanciamientoDTO fuenteDTO) {
        FuenteFinanciamientoDTO updated = fuenteFinanciamientoService.updateFuente(id, fuenteDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFuente(@PathVariable Long id) {
        fuenteFinanciamientoService.deleteFuente(id);
        return ResponseEntity.noContent().build();
    }
}