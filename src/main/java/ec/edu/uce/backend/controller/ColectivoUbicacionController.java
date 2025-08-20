package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.ColectivoUbicacionDTO;
import ec.edu.uce.backend.service.ColectivoUbicacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/colectivo-ubicaciones")
public class ColectivoUbicacionController {

    @Autowired
    private ColectivoUbicacionService colectivoUbicacionService;

    @GetMapping
    public ResponseEntity<List<ColectivoUbicacionDTO>> getAllColectivoUbicaciones() {
        return ResponseEntity.ok(colectivoUbicacionService.getAllColectivoUbicaciones());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ColectivoUbicacionDTO> getColectivoUbicacionById(@PathVariable Long id) {
        ColectivoUbicacionDTO colectivoUbicacion = colectivoUbicacionService.getColectivoUbicacionById(id);
        return colectivoUbicacion != null ? ResponseEntity.ok(colectivoUbicacion) : ResponseEntity.notFound().build();
    }

    @GetMapping("/colectivo/{colectivoSocialId}")
    public ResponseEntity<List<ColectivoUbicacionDTO>> getColectivoUbicacionesByColectivoSocialId(@PathVariable Long colectivoSocialId) {
        return ResponseEntity.ok(colectivoUbicacionService.getColectivoUbicacionesByColectivoSocialId(colectivoSocialId));
    }

    @GetMapping("/ubicacion/{ubicacionId}")
    public ResponseEntity<List<ColectivoUbicacionDTO>> getColectivoUbicacionesByUbicacionId(@PathVariable Long ubicacionId) {
        return ResponseEntity.ok(colectivoUbicacionService.getColectivoUbicacionesByUbicacionId(ubicacionId));
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<ColectivoUbicacionDTO>> getColectivoUbicacionesByEstado(@PathVariable Integer estado) {
        return ResponseEntity.ok(colectivoUbicacionService.getColectivoUbicacionesByEstado(estado));
    }

    @PostMapping
    public ResponseEntity<ColectivoUbicacionDTO> createColectivoUbicacion(@RequestBody ColectivoUbicacionDTO colectivoUbicacionDTO) {
        ColectivoUbicacionDTO created = colectivoUbicacionService.createColectivoUbicacion(colectivoUbicacionDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ColectivoUbicacionDTO> updateColectivoUbicacion(@PathVariable Long id, @RequestBody ColectivoUbicacionDTO colectivoUbicacionDTO) {
        ColectivoUbicacionDTO updated = colectivoUbicacionService.updateColectivoUbicacion(id, colectivoUbicacionDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteColectivoUbicacion(@PathVariable Long id) {
        colectivoUbicacionService.deleteColectivoUbicacion(id);
        return ResponseEntity.noContent().build();
    }
}