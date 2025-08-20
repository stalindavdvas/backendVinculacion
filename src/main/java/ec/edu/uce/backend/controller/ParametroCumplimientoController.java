package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.ParametroCumplimientoDTO;
import ec.edu.uce.backend.service.ParametroCumplimientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parametros-cumplimiento")
public class ParametroCumplimientoController {

    @Autowired
    private ParametroCumplimientoService parametroCumplimientoService;

    @GetMapping
    public ResponseEntity<List<ParametroCumplimientoDTO>> getAllParametros() {
        return ResponseEntity.ok(parametroCumplimientoService.getAllParametros());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParametroCumplimientoDTO> getParametroById(@PathVariable Long id) {
        ParametroCumplimientoDTO parametro = parametroCumplimientoService.getParametroById(id);
        return parametro != null ? ResponseEntity.ok(parametro) : ResponseEntity.notFound().build();
    }

    @GetMapping("/descripcion/{descripcion}")
    public ResponseEntity<List<ParametroCumplimientoDTO>> getParametrosByDescripcion(@PathVariable String descripcion) {
        return ResponseEntity.ok(parametroCumplimientoService.getParametrosByDescripcion(descripcion));
    }

    @GetMapping("/buscar/{descripcion}")
    public ResponseEntity<ParametroCumplimientoDTO> getParametroByDescripcion(@PathVariable String descripcion) {
        ParametroCumplimientoDTO parametro = parametroCumplimientoService.getParametroByDescripcion(descripcion);
        return parametro != null ? ResponseEntity.ok(parametro) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<ParametroCumplimientoDTO> createParametro(@RequestBody ParametroCumplimientoDTO parametroDTO) {
        ParametroCumplimientoDTO created = parametroCumplimientoService.createParametro(parametroDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ParametroCumplimientoDTO> updateParametro(@PathVariable Long id, @RequestBody ParametroCumplimientoDTO parametroDTO) {
        ParametroCumplimientoDTO updated = parametroCumplimientoService.updateParametro(id, parametroDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteParametro(@PathVariable Long id) {
        parametroCumplimientoService.deleteParametro(id);
        return ResponseEntity.noContent().build();
    }
}