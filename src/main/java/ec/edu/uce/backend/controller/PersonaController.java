package ec.edu.uce.backend.controller;

import ec.edu.uce.backend.dto.PersonaDTO;
import ec.edu.uce.backend.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/personas")
public class PersonaController {

    @Autowired
    private PersonaService personaService;

    @GetMapping
    public ResponseEntity<List<PersonaDTO>> getAllPersonas() {
        return ResponseEntity.ok(personaService.getAllPersonas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonaDTO> getPersonaById(@PathVariable Long id) {
        try {
            PersonaDTO persona = personaService.getPersonaById(id);
            return persona != null ? ResponseEntity.ok(persona) : ResponseEntity.notFound().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> createPersona(@RequestBody PersonaDTO personaDTO) {
        try {
            PersonaDTO created = personaService.createPersona(personaDTO);
            return ResponseEntity.ok(created);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ec.edu.uce.backend.dto.MessageResponseDTO(e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updatePersona(@PathVariable Long id, @RequestBody PersonaDTO personaDTO) {
        try {
            PersonaDTO updated = personaService.updatePersona(id, personaDTO);
            return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ec.edu.uce.backend.dto.MessageResponseDTO(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePersona(@PathVariable Long id) {
        try {
            personaService.deletePersona(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ec.edu.uce.backend.dto.MessageResponseDTO(e.getMessage()));
        }
    }

    // Nuevo endpoint para buscar por identificación
    @GetMapping("/identificacion/{identificacion}")
    public ResponseEntity<PersonaDTO> getPersonaByIdentificacion(@PathVariable String identificacion) {
        PersonaDTO persona = personaService.getPersonaByIdentificacion(identificacion);
        return persona != null ? ResponseEntity.ok(persona) : ResponseEntity.notFound().build();
    }
}