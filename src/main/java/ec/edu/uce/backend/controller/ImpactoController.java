package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.ImpactoDTO;
import ec.edu.uce.backend.service.ImpactoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/impactos")
public class ImpactoController {

    @Autowired
    private ImpactoService impactoService;

    @GetMapping
    public ResponseEntity<List<ImpactoDTO>> getAllImpactos() {
        return ResponseEntity.ok(impactoService.getAllImpactos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ImpactoDTO> getImpactoById(@PathVariable Long id) {
        ImpactoDTO impacto = impactoService.getImpactoById(id);
        return impacto != null ? ResponseEntity.ok(impacto) : ResponseEntity.notFound().build();
    }

    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<ImpactoDTO>> getImpactosByTipo(@PathVariable Integer tipo) {
        return ResponseEntity.ok(impactoService.getImpactosByTipo(tipo));
    }

    @GetMapping("/descripcion/{descripcion}")
    public ResponseEntity<List<ImpactoDTO>> getImpactosByDescripcion(@PathVariable String descripcion) {
        return ResponseEntity.ok(impactoService.getImpactosByDescripcion(descripcion));
    }

    @PostMapping
    public ResponseEntity<ImpactoDTO> createImpacto(@RequestBody ImpactoDTO impactoDTO) {
        ImpactoDTO created = impactoService.createImpacto(impactoDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ImpactoDTO> updateImpacto(@PathVariable Long id, @RequestBody ImpactoDTO impactoDTO) {
        ImpactoDTO updated = impactoService.updateImpacto(id, impactoDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteImpacto(@PathVariable Long id) {
        impactoService.deleteImpacto(id);
        return ResponseEntity.noContent().build();
    }
}