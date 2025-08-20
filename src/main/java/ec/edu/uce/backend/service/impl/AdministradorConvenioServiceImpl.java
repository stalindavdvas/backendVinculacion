package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.AdministradorConvenioDTO;
import ec.edu.uce.backend.entity.Persona;
import ec.edu.uce.backend.entity.AdministradorConvenio;
import ec.edu.uce.backend.repository.PersonaRepository;
import ec.edu.uce.backend.repository.AdministradorConvenioRepository;
import ec.edu.uce.backend.service.AdministradorConvenioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdministradorConvenioServiceImpl implements AdministradorConvenioService {

    @Autowired
    private AdministradorConvenioRepository administradorConvenioRepository;

    @Autowired
    private PersonaRepository personaRepository;

    @Override
    public List<AdministradorConvenioDTO> getAllAdministradores() {
        return administradorConvenioRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public AdministradorConvenioDTO getAdministradorById(Long id) {
        return administradorConvenioRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public List<AdministradorConvenioDTO> getAdministradoresByPersonaId(Long personaId) {
        return administradorConvenioRepository.findByPersonaId(personaId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public AdministradorConvenioDTO createAdministrador(AdministradorConvenioDTO administradorDTO) {
        AdministradorConvenio administrador = convertToEntity(administradorDTO);
        AdministradorConvenio saved = administradorConvenioRepository.save(administrador);
        return convertToDto(saved);
    }

    @Override
    public AdministradorConvenioDTO updateAdministrador(Long id, AdministradorConvenioDTO administradorDTO) {
        AdministradorConvenio administrador = administradorConvenioRepository.findById(id).orElse(null);
        if (administrador != null) {
            // Actualizar relación con Persona
            if (administradorDTO.getPersonaId() != null) {
                Persona persona = personaRepository.findById(administradorDTO.getPersonaId()).orElse(null);
                administrador.setPersona(persona);
            }

            AdministradorConvenio updated = administradorConvenioRepository.save(administrador);
            return convertToDto(updated);
        }
        return null;
    }

    @Override
    public void deleteAdministrador(Long id) {
        administradorConvenioRepository.deleteById(id);
    }

    private AdministradorConvenioDTO convertToDto(AdministradorConvenio administrador) {
        return AdministradorConvenioDTO.builder()
                .id(administrador.getId())
                .personaId(administrador.getPersona() != null ? administrador.getPersona().getId() : null)
                .build();
    }

    private AdministradorConvenio convertToEntity(AdministradorConvenioDTO dto) {
        AdministradorConvenio administrador = AdministradorConvenio.builder()
                .id(dto.getId())
                .build();

        // Establecer relación con Persona
        if (dto.getPersonaId() != null) {
            Persona persona = personaRepository.findById(dto.getPersonaId()).orElse(null);
            administrador.setPersona(persona);
        }

        return administrador;
    }
}