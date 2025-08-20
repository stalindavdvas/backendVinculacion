package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.CarreraDTO;
import ec.edu.uce.backend.service.CarreraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carreras")
public class CarreraController {

    @Autowired
    private CarreraService carreraService;

    @GetMapping
    public ResponseEntity<List<CarreraDTO>> getAllCarreras() {
        return ResponseEntity.ok(carreraService.getAllCarreras());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CarreraDTO> getCarreraById(@PathVariable Long id) {
        CarreraDTO carrera = carreraService.getCarreraById(id);
        return carrera != null ? ResponseEntity.ok(carrera) : ResponseEntity.notFound().build();
    }

    @GetMapping("/dependencia/{dependenciaId}")
    public ResponseEntity<List<CarreraDTO>> getCarrerasByDependenciaId(@PathVariable Long dependenciaId) {
        return ResponseEntity.ok(carreraService.getCarrerasByDependenciaId(dependenciaId));
    }

    @GetMapping("/descripcion/{descripcion}")
    public ResponseEntity<List<CarreraDTO>> getCarrerasByDescripcion(@PathVariable String descripcion) {
        return ResponseEntity.ok(carreraService.getCarrerasByDescripcion(descripcion));
    }

    @PostMapping
    public ResponseEntity<CarreraDTO> createCarrera(@RequestBody CarreraDTO carreraDTO) {
        CarreraDTO created = carreraService.createCarrera(carreraDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CarreraDTO> updateCarrera(@PathVariable Long id, @RequestBody CarreraDTO carreraDTO) {
        CarreraDTO updated = carreraService.updateCarrera(id, carreraDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCarrera(@PathVariable Long id) {
        carreraService.deleteCarrera(id);
        return ResponseEntity.noContent().build();
    }
}