package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.DependenciaDTO;
import ec.edu.uce.backend.service.DependenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dependencias")
public class DependenciaController {

    @Autowired
    private DependenciaService dependenciaService;

    @GetMapping
    public ResponseEntity<List<DependenciaDTO>> getAllDependencias() {
        return ResponseEntity.ok(dependenciaService.getAllDependencias());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DependenciaDTO> getDependenciaById(@PathVariable Long id) {
        DependenciaDTO dependencia = dependenciaService.getDependenciaById(id);
        return dependencia != null ? ResponseEntity.ok(dependencia) : ResponseEntity.notFound().build();
    }

    @GetMapping("/descripcion/{descripcion}")
    public ResponseEntity<List<DependenciaDTO>> getDependenciasByDescripcion(@PathVariable String descripcion) {
        return ResponseEntity.ok(dependenciaService.getDependenciasByDescripcion(descripcion));
    }

    @GetMapping("/buscar/{descripcion}")
    public ResponseEntity<DependenciaDTO> getDependenciaByDescripcion(@PathVariable String descripcion) {
        DependenciaDTO dependencia = dependenciaService.getDependenciaByDescripcion(descripcion);
        return dependencia != null ? ResponseEntity.ok(dependencia) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<DependenciaDTO> createDependencia(@RequestBody DependenciaDTO dependenciaDTO) {
        DependenciaDTO created = dependenciaService.createDependencia(dependenciaDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DependenciaDTO> updateDependencia(@PathVariable Long id, @RequestBody DependenciaDTO dependenciaDTO) {
        DependenciaDTO updated = dependenciaService.updateDependencia(id, dependenciaDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDependencia(@PathVariable Long id) {
        dependenciaService.deleteDependencia(id);
        return ResponseEntity.noContent().build();
    }
}