package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.PersonaDTO;

import java.util.List;

public interface PersonaService {
    List<PersonaDTO> getAllPersonas();
    PersonaDTO getPersonaById(Long id);
    PersonaDTO createPersona(PersonaDTO personaDTO);
    PersonaDTO updatePersona(Long id, PersonaDTO personaDTO);
    void deletePersona(Long id);
    // Nuevos métodos para validación
    boolean existsByIdentificacion(String identificacion);
    PersonaDTO getPersonaByIdentificacion(String identificacion);
}