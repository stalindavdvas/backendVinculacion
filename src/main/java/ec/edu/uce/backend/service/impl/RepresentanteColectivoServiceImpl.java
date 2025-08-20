package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.RepresentanteColectivoDTO;
import ec.edu.uce.backend.entity.Persona;
import ec.edu.uce.backend.entity.RepresentanteColectivo;
import ec.edu.uce.backend.repository.PersonaRepository;
import ec.edu.uce.backend.repository.RepresentanteColectivoRepository;
import ec.edu.uce.backend.service.RepresentanteColectivoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RepresentanteColectivoServiceImpl implements RepresentanteColectivoService {

    @Autowired
    private RepresentanteColectivoRepository representanteColectivoRepository;

    @Autowired
    private PersonaRepository personaRepository;

    @Override
    public List<RepresentanteColectivoDTO> getAllRepresentantes() {
        return representanteColectivoRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public RepresentanteColectivoDTO getRepresentanteById(Long id) {
        return representanteColectivoRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public List<RepresentanteColectivoDTO> getRepresentantesByColectivoSocialId(Long colectivoSocialId) {
        return representanteColectivoRepository.findByColectivoSocialId(colectivoSocialId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<RepresentanteColectivoDTO> getRepresentantesByCreatedBy(Long createdBy) {
        return representanteColectivoRepository.findByCreatedBy(createdBy).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<RepresentanteColectivoDTO> getRepresentantesByPersonaId(Long personaId) {
        return representanteColectivoRepository.findByPersonaId(personaId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<RepresentanteColectivoDTO> getRepresentantesByEstado(Integer estado) {
        return representanteColectivoRepository.findByEstado(estado).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public RepresentanteColectivoDTO createRepresentante(RepresentanteColectivoDTO representanteDTO) {
        RepresentanteColectivo representante = convertToEntity(representanteDTO);
        RepresentanteColectivo saved = representanteColectivoRepository.save(representante);
        return convertToDto(saved);
    }

    @Override
    public RepresentanteColectivoDTO updateRepresentante(Long id, RepresentanteColectivoDTO representanteDTO) {
        RepresentanteColectivo representante = representanteColectivoRepository.findById(id).orElse(null);
        if (representante != null) {
            representante.setColectivoSocialId(representanteDTO.getColectivoSocialId());
            representante.setCreatedBy(representanteDTO.getCreatedBy());
            representante.setEstado(representanteDTO.getEstado());

            // Actualizar relación con Persona
            if (representanteDTO.getPersonaId() != null) {
                Persona persona = personaRepository.findById(representanteDTO.getPersonaId()).orElse(null);
                representante.setPersona(persona);
            }

            RepresentanteColectivo updated = representanteColectivoRepository.save(representante);
            return convertToDto(updated);
        }
        return null;
    }

    @Override
    public void deleteRepresentante(Long id) {
        representanteColectivoRepository.deleteById(id);
    }

    private RepresentanteColectivoDTO convertToDto(RepresentanteColectivo representante) {
        return RepresentanteColectivoDTO.builder()
                .id(representante.getId())
                .colectivoSocialId(representante.getColectivoSocialId())
                .createdBy(representante.getCreatedBy())
                .personaId(representante.getPersona() != null ? representante.getPersona().getId() : null)
                .estado(representante.getEstado())
                .build();
    }

    private RepresentanteColectivo convertToEntity(RepresentanteColectivoDTO dto) {
        RepresentanteColectivo representante = RepresentanteColectivo.builder()
                .id(dto.getId())
                .colectivoSocialId(dto.getColectivoSocialId())
                .createdBy(dto.getCreatedBy())
                .estado(dto.getEstado())
                .build();

        // Establecer relación con Persona
        if (dto.getPersonaId() != null) {
            Persona persona = personaRepository.findById(dto.getPersonaId()).orElse(null);
            representante.setPersona(persona);
        }

        return representante;
    }
}