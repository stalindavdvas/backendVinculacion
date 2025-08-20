package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.ProyectoDTO;
import ec.edu.uce.backend.service.ProyectoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proyectos")
public class ProyectoController {

    @Autowired
    private ProyectoService proyectoService;

    @GetMapping
    public ResponseEntity<List<ProyectoDTO>> getAllProyectos() {
        return ResponseEntity.ok(proyectoService.getAllProyectos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProyectoDTO> getProyectoById(@PathVariable Long id) {
        ProyectoDTO proyecto = proyectoService.getProyectoById(id);
        return proyecto != null ? ResponseEntity.ok(proyecto) : ResponseEntity.notFound().build();
    }

    @GetMapping("/created-by/{createdBy}")
    public ResponseEntity<List<ProyectoDTO>> getProyectosByCreatedBy(@PathVariable Long createdBy) {
        return ResponseEntity.ok(proyectoService.getProyectosByCreatedBy(createdBy));
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<ProyectoDTO>> getProyectosByEstado(@PathVariable Integer estado) {
        return ResponseEntity.ok(proyectoService.getProyectosByEstado(estado));
    }

    @GetMapping("/tipo-disciplina/{tipoDisciplina}")
    public ResponseEntity<List<ProyectoDTO>> getProyectosByTipoDisciplina(@PathVariable Integer tipoDisciplina) {
        return ResponseEntity.ok(proyectoService.getProyectosByTipoDisciplina(tipoDisciplina));
    }

    @GetMapping("/codigo/{codigo}")
    public ResponseEntity<List<ProyectoDTO>> getProyectosByCodigo(@PathVariable String codigo) {
        return ResponseEntity.ok(proyectoService.getProyectosByCodigo(codigo));
    }

    @PostMapping
    public ResponseEntity<ProyectoDTO> createProyecto(@RequestBody ProyectoDTO proyectoDTO) {
        ProyectoDTO created = proyectoService.createProyecto(proyectoDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProyectoDTO> updateProyecto(@PathVariable Long id, @RequestBody ProyectoDTO proyectoDTO) {
        ProyectoDTO updated = proyectoService.updateProyecto(id, proyectoDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProyecto(@PathVariable Long id) {
        proyectoService.deleteProyecto(id);
        return ResponseEntity.noContent().build();
    }
}