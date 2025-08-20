package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.RepresentanteConvenioDTO;
import ec.edu.uce.backend.entity.Persona;
import ec.edu.uce.backend.entity.RepresentanteConvenio;
import ec.edu.uce.backend.repository.PersonaRepository;
import ec.edu.uce.backend.repository.RepresentanteConvenioRepository;
import ec.edu.uce.backend.service.RepresentanteConvenioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RepresentanteConvenioServiceImpl implements RepresentanteConvenioService {

    @Autowired
    private RepresentanteConvenioRepository representanteConvenioRepository;

    @Autowired
    private PersonaRepository personaRepository;

    @Override
    public List<RepresentanteConvenioDTO> getAllRepresentantes() {
        return representanteConvenioRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public RepresentanteConvenioDTO getRepresentanteById(Long id) {
        return representanteConvenioRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public List<RepresentanteConvenioDTO> getRepresentantesByPersonaId(Long personaId) {
        return representanteConvenioRepository.findByPersonaId(personaId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public RepresentanteConvenioDTO createRepresentante(RepresentanteConvenioDTO representanteDTO) {
        RepresentanteConvenio representante = convertToEntity(representanteDTO);
        RepresentanteConvenio saved = representanteConvenioRepository.save(representante);
        return convertToDto(saved);
    }

    @Override
    public RepresentanteConvenioDTO updateRepresentante(Long id, RepresentanteConvenioDTO representanteDTO) {
        RepresentanteConvenio representante = representanteConvenioRepository.findById(id).orElse(null);
        if (representante != null) {
            // Actualizar relación con Persona
            if (representanteDTO.getPersonaId() != null) {
                Persona persona = personaRepository.findById(representanteDTO.getPersonaId()).orElse(null);
                representante.setPersona(persona);
            }

            RepresentanteConvenio updated = representanteConvenioRepository.save(representante);
            return convertToDto(updated);
        }
        return null;
    }

    @Override
    public void deleteRepresentante(Long id) {
        representanteConvenioRepository.deleteById(id);
    }

    private RepresentanteConvenioDTO convertToDto(RepresentanteConvenio representante) {
        return RepresentanteConvenioDTO.builder()
                .id(representante.getId())
                .personaId(representante.getPersona() != null ? representante.getPersona().getId() : null)
                .build();
    }

    private RepresentanteConvenio convertToEntity(RepresentanteConvenioDTO dto) {
        RepresentanteConvenio representante = RepresentanteConvenio.builder()
                .id(dto.getId())
                .build();

        // Establecer relación con Persona
        if (dto.getPersonaId() != null) {
            Persona persona = personaRepository.findById(dto.getPersonaId()).orElse(null);
            representante.setPersona(persona);
        }

        return representante;
    }
}