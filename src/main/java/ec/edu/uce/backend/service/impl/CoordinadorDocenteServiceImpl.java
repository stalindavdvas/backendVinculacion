package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.CoordinadorDocenteDTO;
import ec.edu.uce.backend.entity.Persona;
import ec.edu.uce.backend.entity.Carrera;
import ec.edu.uce.backend.entity.CoordinadorDocente;
import ec.edu.uce.backend.repository.PersonaRepository;
import ec.edu.uce.backend.repository.CarreraRepository;
import ec.edu.uce.backend.repository.CoordinadorDocenteRepository;
import ec.edu.uce.backend.service.CoordinadorDocenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CoordinadorDocenteServiceImpl implements CoordinadorDocenteService {

    @Autowired
    private CoordinadorDocenteRepository coordinadorDocenteRepository;

    @Autowired
    private PersonaRepository personaRepository;

    @Autowired
    private CarreraRepository carreraRepository;

    @Override
    public List<CoordinadorDocenteDTO> getAllCoordinadores() {
        return coordinadorDocenteRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public CoordinadorDocenteDTO getCoordinadorById(Long id) {
        return coordinadorDocenteRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public List<CoordinadorDocenteDTO> getCoordinadoresByPersonaId(Long personaId) {
        return coordinadorDocenteRepository.findByPersonaId(personaId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<CoordinadorDocenteDTO> getCoordinadoresByCarreraId(Long carreraId) {
        return coordinadorDocenteRepository.findByCarreraId(carreraId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public CoordinadorDocenteDTO createCoordinador(CoordinadorDocenteDTO coordinadorDTO) {
        CoordinadorDocente coordinador = convertToEntity(coordinadorDTO);
        CoordinadorDocente saved = coordinadorDocenteRepository.save(coordinador);
        return convertToDto(saved);
    }

    @Override
    public CoordinadorDocenteDTO updateCoordinador(Long id, CoordinadorDocenteDTO coordinadorDTO) {
        CoordinadorDocente coordinador = coordinadorDocenteRepository.findById(id).orElse(null);
        if (coordinador != null) {
            // Actualizar relación con Persona
            if (coordinadorDTO.getPersonaId() != null) {
                Persona persona = personaRepository.findById(coordinadorDTO.getPersonaId()).orElse(null);
                coordinador.setPersona(persona);
            }

            // Actualizar relación con Carrera
            if (coordinadorDTO.getCarreraId() != null) {
                Carrera carrera = carreraRepository.findById(coordinadorDTO.getCarreraId()).orElse(null);
                coordinador.setCarrera(carrera);
            }

            CoordinadorDocente updated = coordinadorDocenteRepository.save(coordinador);
            return convertToDto(updated);
        }
        return null;
    }

    @Override
    public void deleteCoordinador(Long id) {
        coordinadorDocenteRepository.deleteById(id);
    }

    private CoordinadorDocenteDTO convertToDto(CoordinadorDocente coordinador) {
        return CoordinadorDocenteDTO.builder()
                .id(coordinador.getId())
                .personaId(coordinador.getPersona() != null ? coordinador.getPersona().getId() : null)
                .carreraId(coordinador.getCarrera() != null ? coordinador.getCarrera().getId() : null)
                .build();
    }

    private CoordinadorDocente convertToEntity(CoordinadorDocenteDTO dto) {
        CoordinadorDocente coordinador = CoordinadorDocente.builder()
                .id(dto.getId())
                .build();

        // Establecer relación con Persona
        if (dto.getPersonaId() != null) {
            Persona persona = personaRepository.findById(dto.getPersonaId()).orElse(null);
            coordinador.setPersona(persona);
        }

        // Establecer relación con Carrera
        if (dto.getCarreraId() != null) {
            Carrera carrera = carreraRepository.findById(dto.getCarreraId()).orElse(null);
            coordinador.setCarrera(carrera);
        }

        return coordinador;
    }
}