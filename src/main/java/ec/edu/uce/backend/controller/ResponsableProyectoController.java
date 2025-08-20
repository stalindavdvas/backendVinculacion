package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.ResponsableProyectoDTO;
import ec.edu.uce.backend.service.ResponsableProyectoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/responsables-proyecto")
public class ResponsableProyectoController {

    @Autowired
    private ResponsableProyectoService responsableProyectoService;

    @GetMapping
    public ResponseEntity<List<ResponsableProyectoDTO>> getAllResponsables() {
        return ResponseEntity.ok(responsableProyectoService.getAllResponsables());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponsableProyectoDTO> getResponsableById(@PathVariable Long id) {
        ResponsableProyectoDTO responsable = responsableProyectoService.getResponsableById(id);
        return responsable != null ? ResponseEntity.ok(responsable) : ResponseEntity.notFound().build();
    }

    @GetMapping("/persona/{personaId}")
    public ResponseEntity<List<ResponsableProyectoDTO>> getResponsablesByPersonaId(@PathVariable Long personaId) {
        return ResponseEntity.ok(responsableProyectoService.getResponsablesByPersonaId(personaId));
    }

    @PostMapping
    public ResponseEntity<ResponsableProyectoDTO> createResponsable(@RequestBody ResponsableProyectoDTO responsableDTO) {
        ResponsableProyectoDTO created = responsableProyectoService.createResponsable(responsableDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponsableProyectoDTO> updateResponsable(@PathVariable Long id, @RequestBody ResponsableProyectoDTO responsableDTO) {
        ResponsableProyectoDTO updated = responsableProyectoService.updateResponsable(id, responsableDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResponsable(@PathVariable Long id) {
        responsableProyectoService.deleteResponsable(id);
        return ResponseEntity.noContent().build();
    }
}