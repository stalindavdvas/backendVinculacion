package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.RepresentanteColectivoDTO;
import ec.edu.uce.backend.service.RepresentanteColectivoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/representantes-colectivo")
public class RepresentanteColectivoController {

    @Autowired
    private RepresentanteColectivoService representanteColectivoService;

    @GetMapping
    public ResponseEntity<List<RepresentanteColectivoDTO>> getAllRepresentantes() {
        return ResponseEntity.ok(representanteColectivoService.getAllRepresentantes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RepresentanteColectivoDTO> getRepresentanteById(@PathVariable Long id) {
        RepresentanteColectivoDTO representante = representanteColectivoService.getRepresentanteById(id);
        return representante != null ? ResponseEntity.ok(representante) : ResponseEntity.notFound().build();
    }

    @GetMapping("/colectivo/{colectivoSocialId}")
    public ResponseEntity<List<RepresentanteColectivoDTO>> getRepresentantesByColectivoSocialId(@PathVariable Long colectivoSocialId) {
        return ResponseEntity.ok(representanteColectivoService.getRepresentantesByColectivoSocialId(colectivoSocialId));
    }

    @GetMapping("/created-by/{createdBy}")
    public ResponseEntity<List<RepresentanteColectivoDTO>> getRepresentantesByCreatedBy(@PathVariable Long createdBy) {
        return ResponseEntity.ok(representanteColectivoService.getRepresentantesByCreatedBy(createdBy));
    }

    @GetMapping("/persona/{personaId}")
    public ResponseEntity<List<RepresentanteColectivoDTO>> getRepresentantesByPersonaId(@PathVariable Long personaId) {
        return ResponseEntity.ok(representanteColectivoService.getRepresentantesByPersonaId(personaId));
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<RepresentanteColectivoDTO>> getRepresentantesByEstado(@PathVariable Integer estado) {
        return ResponseEntity.ok(representanteColectivoService.getRepresentantesByEstado(estado));
    }

    @PostMapping
    public ResponseEntity<RepresentanteColectivoDTO> createRepresentante(@RequestBody RepresentanteColectivoDTO representanteDTO) {
        RepresentanteColectivoDTO created = representanteColectivoService.createRepresentante(representanteDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RepresentanteColectivoDTO> updateRepresentante(@PathVariable Long id, @RequestBody RepresentanteColectivoDTO representanteDTO) {
        RepresentanteColectivoDTO updated = representanteColectivoService.updateRepresentante(id, representanteDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRepresentante(@PathVariable Long id) {
        representanteColectivoService.deleteRepresentante(id);
        return ResponseEntity.noContent().build();
    }
}