package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.ColectivoSocialDTO;
import ec.edu.uce.backend.service.ColectivoSocialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/colectivos")
public class ColectivoSocialController {

    @Autowired
    private ColectivoSocialService colectivoSocialService;

    @GetMapping
    public ResponseEntity<List<ColectivoSocialDTO>> getAllColectivos() {
        return ResponseEntity.ok(colectivoSocialService.getAllColectivos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ColectivoSocialDTO> getColectivoById(@PathVariable Long id) {
        ColectivoSocialDTO colectivo = colectivoSocialService.getColectivoById(id);
        return colectivo != null ? ResponseEntity.ok(colectivo) : ResponseEntity.notFound().build();
    }

    @GetMapping("/created-by/{createdBy}")
    public ResponseEntity<List<ColectivoSocialDTO>> getColectivosByCreatedBy(@PathVariable Long createdBy) {
        return ResponseEntity.ok(colectivoSocialService.getColectivosByCreatedBy(createdBy));
    }

    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<ColectivoSocialDTO>> getColectivosByTipo(@PathVariable Integer tipo) {
        return ResponseEntity.ok(colectivoSocialService.getColectivosByTipo(tipo));
    }

    @PostMapping
    public ResponseEntity<ColectivoSocialDTO> createColectivo(@RequestBody ColectivoSocialDTO colectivoDTO) {
        ColectivoSocialDTO created = colectivoSocialService.createColectivo(colectivoDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ColectivoSocialDTO> updateColectivo(@PathVariable Long id, @RequestBody ColectivoSocialDTO colectivoDTO) {
        ColectivoSocialDTO updated = colectivoSocialService.updateColectivo(id, colectivoDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteColectivo(@PathVariable Long id) {
        colectivoSocialService.deleteColectivo(id);
        return ResponseEntity.noContent().build();
    }
}