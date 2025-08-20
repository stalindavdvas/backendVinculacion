package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.ProyectoProgConvDTO;
import ec.edu.uce.backend.service.ProyectoProgConvService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proyecto-prog-conv")
public class ProyectoProgConvController {

    @Autowired
    private ProyectoProgConvService proyectoProgConvService;

    @GetMapping
    public ResponseEntity<List<ProyectoProgConvDTO>> getAllProyectoProgConvs() {
        return ResponseEntity.ok(proyectoProgConvService.getAllProyectoProgConvs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProyectoProgConvDTO> getProyectoProgConvById(@PathVariable Long id) {
        ProyectoProgConvDTO proyectoProgConv = proyectoProgConvService.getProyectoProgConvById(id);
        return proyectoProgConv != null ? ResponseEntity.ok(proyectoProgConv) : ResponseEntity.notFound().build();
    }

    @GetMapping("/proyecto/{proyectoId}")
    public ResponseEntity<List<ProyectoProgConvDTO>> getProyectoProgConvsByProyectoId(@PathVariable Long proyectoId) {
        return ResponseEntity.ok(proyectoProgConvService.getProyectoProgConvsByProyectoId(proyectoId));
    }

    @GetMapping("/programa/{programaId}")
    public ResponseEntity<List<ProyectoProgConvDTO>> getProyectoProgConvsByProgramaId(@PathVariable Long programaId) {
        return ResponseEntity.ok(proyectoProgConvService.getProyectoProgConvsByProgramaId(programaId));
    }

    @GetMapping("/convenio/{convenioId}")
    public ResponseEntity<List<ProyectoProgConvDTO>> getProyectoProgConvsByConvenioId(@PathVariable Long convenioId) {
        return ResponseEntity.ok(proyectoProgConvService.getProyectoProgConvsByConvenioId(convenioId));
    }

    @GetMapping("/created-by/{createdBy}")
    public ResponseEntity<List<ProyectoProgConvDTO>> getProyectoProgConvsByCreatedBy(@PathVariable Long createdBy) {
        return ResponseEntity.ok(proyectoProgConvService.getProyectoProgConvsByCreatedBy(createdBy));
    }

    @GetMapping("/estado/{estadoProceso}")
    public ResponseEntity<List<ProyectoProgConvDTO>> getProyectoProgConvsByEstadoProceso(@PathVariable Integer estadoProceso) {
        return ResponseEntity.ok(proyectoProgConvService.getProyectoProgConvsByEstadoProceso(estadoProceso));
    }

    @GetMapping("/carrera/{carreraId}")
    public ResponseEntity<List<ProyectoProgConvDTO>> getProyectoProgConvsByCarreraId(@PathVariable Long carreraId) {
        return ResponseEntity.ok(proyectoProgConvService.getProyectoProgConvsByCarreraId(carreraId));
    }

    @GetMapping("/periodo/{periodoAcademicoId}")
    public ResponseEntity<List<ProyectoProgConvDTO>> getProyectoProgConvsByPeriodoAcademicoId(@PathVariable Long periodoAcademicoId) {
        return ResponseEntity.ok(proyectoProgConvService.getProyectoProgConvsByPeriodoAcademicoId(periodoAcademicoId));
    }

    @PostMapping
    public ResponseEntity<ProyectoProgConvDTO> createProyectoProgConv(@RequestBody ProyectoProgConvDTO proyectoProgConvDTO) {
        ProyectoProgConvDTO created = proyectoProgConvService.createProyectoProgConv(proyectoProgConvDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProyectoProgConvDTO> updateProyectoProgConv(@PathVariable Long id, @RequestBody ProyectoProgConvDTO proyectoProgConvDTO) {
        ProyectoProgConvDTO updated = proyectoProgConvService.updateProyectoProgConv(id, proyectoProgConvDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProyectoProgConv(@PathVariable Long id) {
        proyectoProgConvService.deleteProyectoProgConv(id);
        return ResponseEntity.noContent().build();
    }
}