package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.RepresentanteConvenioDTO;
import ec.edu.uce.backend.service.RepresentanteConvenioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/representantes-convenio")
public class RepresentanteConvenioController {

    @Autowired
    private RepresentanteConvenioService representanteConvenioService;

    @GetMapping
    public ResponseEntity<List<RepresentanteConvenioDTO>> getAllRepresentantes() {
        return ResponseEntity.ok(representanteConvenioService.getAllRepresentantes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RepresentanteConvenioDTO> getRepresentanteById(@PathVariable Long id) {
        RepresentanteConvenioDTO representante = representanteConvenioService.getRepresentanteById(id);
        return representante != null ? ResponseEntity.ok(representante) : ResponseEntity.notFound().build();
    }

    @GetMapping("/persona/{personaId}")
    public ResponseEntity<List<RepresentanteConvenioDTO>> getRepresentantesByPersonaId(@PathVariable Long personaId) {
        return ResponseEntity.ok(representanteConvenioService.getRepresentantesByPersonaId(personaId));
    }

    @PostMapping
    public ResponseEntity<RepresentanteConvenioDTO> createRepresentante(@RequestBody RepresentanteConvenioDTO representanteDTO) {
        RepresentanteConvenioDTO created = representanteConvenioService.createRepresentante(representanteDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RepresentanteConvenioDTO> updateRepresentante(@PathVariable Long id, @RequestBody RepresentanteConvenioDTO representanteDTO) {
        RepresentanteConvenioDTO updated = representanteConvenioService.updateRepresentante(id, representanteDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRepresentante(@PathVariable Long id) {
        representanteConvenioService.deleteRepresentante(id);
        return ResponseEntity.noContent().build();
    }
}