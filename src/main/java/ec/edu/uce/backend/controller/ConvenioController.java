package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.ConvenioDTO;
import ec.edu.uce.backend.service.ConvenioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/convenios")
public class ConvenioController {

    @Autowired
    private ConvenioService convenioService;

    @GetMapping
    public ResponseEntity<List<ConvenioDTO>> getAllConvenios() {
        return ResponseEntity.ok(convenioService.getAllConvenios());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConvenioDTO> getConvenioById(@PathVariable Long id) {
        ConvenioDTO convenio = convenioService.getConvenioById(id);
        return convenio != null ? ResponseEntity.ok(convenio) : ResponseEntity.notFound().build();
    }

    @GetMapping("/created-by/{createdBy}")
    public ResponseEntity<List<ConvenioDTO>> getConveniosByCreatedBy(@PathVariable Long createdBy) {
        return ResponseEntity.ok(convenioService.getConveniosByCreatedBy(createdBy));
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<ConvenioDTO>> getConveniosByEstado(@PathVariable Integer estado) {
        return ResponseEntity.ok(convenioService.getConveniosByEstado(estado));
    }

    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<ConvenioDTO>> getConveniosByTipo(@PathVariable Integer tipo) {
        return ResponseEntity.ok(convenioService.getConveniosByTipo(tipo));
    }

    @PostMapping
    public ResponseEntity<ConvenioDTO> createConvenio(@RequestBody ConvenioDTO convenioDTO) {
        ConvenioDTO created = convenioService.createConvenio(convenioDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ConvenioDTO> updateConvenio(@PathVariable Long id, @RequestBody ConvenioDTO convenioDTO) {
        ConvenioDTO updated = convenioService.updateConvenio(id, convenioDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteConvenio(@PathVariable Long id) {
        convenioService.deleteConvenio(id);
        return ResponseEntity.noContent().build();
    }
}