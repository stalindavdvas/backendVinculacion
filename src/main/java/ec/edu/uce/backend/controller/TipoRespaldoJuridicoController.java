package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.TipoRespaldoJuridicoDTO;
import ec.edu.uce.backend.service.TipoRespaldoJuridicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tipos-respaldo")
public class TipoRespaldoJuridicoController {

    @Autowired
    private TipoRespaldoJuridicoService tipoRespaldoJuridicoService;

    @GetMapping
    public ResponseEntity<List<TipoRespaldoJuridicoDTO>> getAllTiposRespaldo() {
        return ResponseEntity.ok(tipoRespaldoJuridicoService.getAllTiposRespaldo());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoRespaldoJuridicoDTO> getTipoRespaldoById(@PathVariable Long id) {
        TipoRespaldoJuridicoDTO tipoRespaldo = tipoRespaldoJuridicoService.getTipoRespaldoById(id);
        return tipoRespaldo != null ? ResponseEntity.ok(tipoRespaldo) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<TipoRespaldoJuridicoDTO> createTipoRespaldo(@RequestBody TipoRespaldoJuridicoDTO tipoRespaldoDTO) {
        TipoRespaldoJuridicoDTO created = tipoRespaldoJuridicoService.createTipoRespaldo(tipoRespaldoDTO);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TipoRespaldoJuridicoDTO> updateTipoRespaldo(@PathVariable Long id, @RequestBody TipoRespaldoJuridicoDTO tipoRespaldoDTO) {
        TipoRespaldoJuridicoDTO updated = tipoRespaldoJuridicoService.updateTipoRespaldo(id, tipoRespaldoDTO);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTipoRespaldo(@PathVariable Long id) {
        tipoRespaldoJuridicoService.deleteTipoRespaldo(id);
        return ResponseEntity.noContent().build();
    }
}