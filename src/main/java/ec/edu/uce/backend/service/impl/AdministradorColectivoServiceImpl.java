package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.AdministradorColectivoDTO;
import ec.edu.uce.backend.entity.Persona;
import ec.edu.uce.backend.entity.AdministradorColectivo;
import ec.edu.uce.backend.repository.PersonaRepository;
import ec.edu.uce.backend.repository.AdministradorColectivoRepository;
import ec.edu.uce.backend.service.AdministradorColectivoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdministradorColectivoServiceImpl implements AdministradorColectivoService {

    @Autowired
    private AdministradorColectivoRepository administradorColectivoRepository;

    @Autowired
    private PersonaRepository personaRepository;

    @Override
    public List<AdministradorColectivoDTO> getAllAdministradores() {
        return administradorColectivoRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public AdministradorColectivoDTO getAdministradorById(Long id) {
        return administradorColectivoRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public List<AdministradorColectivoDTO> getAdministradoresByColectivoSocialId(Long colectivoSocialId) {
        return administradorColectivoRepository.findByColectivoSocialId(colectivoSocialId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<AdministradorColectivoDTO> getAdministradoresByCreatedBy(Long createdBy) {
        return administradorColectivoRepository.findByCreatedBy(createdBy).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<AdministradorColectivoDTO> getAdministradoresByPersonaId(Long personaId) {
        return administradorColectivoRepository.findByPersonaId(personaId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public AdministradorColectivoDTO createAdministrador(AdministradorColectivoDTO administradorDTO) {
        AdministradorColectivo administrador = convertToEntity(administradorDTO);
        AdministradorColectivo saved = administradorColectivoRepository.save(administrador);
        return convertToDto(saved);
    }

    @Override
    public AdministradorColectivoDTO updateAdministrador(Long id, AdministradorColectivoDTO administradorDTO) {
        AdministradorColectivo administrador = administradorColectivoRepository.findById(id).orElse(null);
        if (administrador != null) {
            administrador.setColectivoSocialId(administradorDTO.getColectivoSocialId());
            administrador.setCreatedBy(administradorDTO.getCreatedBy());

            // Actualizar relación con Persona
            if (administradorDTO.getPersonaId() != null) {
                Persona persona = personaRepository.findById(administradorDTO.getPersonaId()).orElse(null);
                administrador.setPersona(persona);
            }

            AdministradorColectivo updated = administradorColectivoRepository.save(administrador);
            return convertToDto(updated);
        }
        return null;
    }

    @Override
    public void deleteAdministrador(Long id) {
        administradorColectivoRepository.deleteById(id);
    }

    private AdministradorColectivoDTO convertToDto(AdministradorColectivo administrador) {
        return AdministradorColectivoDTO.builder()
                .id(administrador.getId())
                .colectivoSocialId(administrador.getColectivoSocialId())
                .createdBy(administrador.getCreatedBy())
                .personaId(administrador.getPersona() != null ? administrador.getPersona().getId() : null)
                .build();
    }

    private AdministradorColectivo convertToEntity(AdministradorColectivoDTO dto) {
        AdministradorColectivo administrador = AdministradorColectivo.builder()
                .id(dto.getId())
                .colectivoSocialId(dto.getColectivoSocialId())
                .createdBy(dto.getCreatedBy())
                .build();

        // Establecer relación con Persona
        if (dto.getPersonaId() != null) {
            Persona persona = personaRepository.findById(dto.getPersonaId()).orElse(null);
            administrador.setPersona(persona);
        }

        return administrador;
    }
}