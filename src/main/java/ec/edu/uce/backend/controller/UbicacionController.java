package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.UbicacionDTO;
import ec.edu.uce.backend.service.UbicacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ubicaciones")
public class UbicacionController {

    @Autowired
    private UbicacionService ubicacionService;

    @GetMapping
    public ResponseEntity<List<UbicacionDTO>> getAllUbicaciones() {
        return ResponseEntity.ok(ubicacionService.getAllUbicaciones());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UbicacionDTO> getUbicacionById(@PathVariable Long id) {
        UbicacionDTO ubicacion = ubicacionService.getUbicacionById(id);
        return ubicacion != null ? ResponseEntity.ok(ubicacion) : ResponseEntity.notFound().build();
    }

    @GetMapping("/padre/{padreId}")
    public ResponseEntity<List<UbicacionDTO>> getUbicacionesByPadreId(@PathVariable Long padreId) {
        return ResponseEntity.ok(ubicacionService.getUbicacionesByPadreId(padreId));
    }

    @PostMapping
    public ResponseEntity<UbicacionDTO> createUbicacion(@RequestBody UbicacionDTO ubicacionDTO) {
        UbicacionDTO created = ubicacionService.createUbicacion(ubicacionDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UbicacionDTO> updateUbicacion(@PathVariable Long id, @RequestBody UbicacionDTO ubicacionDTO) {
        UbicacionDTO updated = ubicacionService.updateUbicacion(id, ubicacionDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUbicacion(@PathVariable Long id) {
        ubicacionService.deleteUbicacion(id);
        return ResponseEntity.noContent().build();
    }
}