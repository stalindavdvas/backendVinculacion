package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.ResponsableProyectoDTO;
import ec.edu.uce.backend.entity.Persona;
import ec.edu.uce.backend.entity.ResponsableProyecto;
import ec.edu.uce.backend.repository.PersonaRepository;
import ec.edu.uce.backend.repository.ResponsableProyectoRepository;
import ec.edu.uce.backend.service.ResponsableProyectoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ResponsableProyectoServiceImpl implements ResponsableProyectoService {

    @Autowired
    private ResponsableProyectoRepository responsableProyectoRepository;

    @Autowired
    private PersonaRepository personaRepository;

    @Override
    public List<ResponsableProyectoDTO> getAllResponsables() {
        return responsableProyectoRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ResponsableProyectoDTO getResponsableById(Long id) {
        return responsableProyectoRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public List<ResponsableProyectoDTO> getResponsablesByPersonaId(Long personaId) {
        return responsableProyectoRepository.findByPersonaId(personaId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ResponsableProyectoDTO createResponsable(ResponsableProyectoDTO responsableDTO) {
        ResponsableProyecto responsable = convertToEntity(responsableDTO);
        ResponsableProyecto saved = responsableProyectoRepository.save(responsable);
        return convertToDto(saved);
    }

    @Override
    public ResponsableProyectoDTO updateResponsable(Long id, ResponsableProyectoDTO responsableDTO) {
        ResponsableProyecto responsable = responsableProyectoRepository.findById(id).orElse(null);
        if (responsable != null) {
            // Actualizar relación con Persona
            if (responsableDTO.getPersonaId() != null) {
                Persona persona = personaRepository.findById(responsableDTO.getPersonaId()).orElse(null);
                responsable.setPersona(persona);
            }

            ResponsableProyecto updated = responsableProyectoRepository.save(responsable);
            return convertToDto(updated);
        }
        return null;
    }

    @Override
    public void deleteResponsable(Long id) {
        responsableProyectoRepository.deleteById(id);
    }

    private ResponsableProyectoDTO convertToDto(ResponsableProyecto responsable) {
        return ResponsableProyectoDTO.builder()
                .id(responsable.getId())
                .personaId(responsable.getPersona() != null ? responsable.getPersona().getId() : null)
                .build();
    }

    private ResponsableProyecto convertToEntity(ResponsableProyectoDTO dto) {
        ResponsableProyecto responsable = ResponsableProyecto.builder()
                .id(dto.getId())
                .build();

        // Establecer relación con Persona
        if (dto.getPersonaId() != null) {
            Persona persona = personaRepository.findById(dto.getPersonaId()).orElse(null);
            responsable.setPersona(persona);
        }

        return responsable;
    }
}