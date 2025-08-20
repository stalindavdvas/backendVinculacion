package ec.edu.uce.backend.service.impl;
import ec.edu.uce.backend.dto.PersonaDTO;
import ec.edu.uce.backend.entity.Persona;
import ec.edu.uce.backend.repository.PersonaRepository;
import ec.edu.uce.backend.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PersonaServiceImpl implements PersonaService {

    @Autowired
    private PersonaRepository personaRepository;

    @Override
    public List<PersonaDTO> getAllPersonas() {
        return personaRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public PersonaDTO getPersonaById(Long id) {
        return personaRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public PersonaDTO createPersona(PersonaDTO personaDTO) {
        // Validar que la identificación sea única
        if (personaDTO.getIdentificacion() != null &&
                existsByIdentificacion(personaDTO.getIdentificacion())) {
            throw new RuntimeException("Ya existe una persona con la identificación: " + personaDTO.getIdentificacion());
        }

        // Validar que el mail personal sea único
        if (personaDTO.getMailPersonal() != null &&
                personaRepository.findByMailPersonal(personaDTO.getMailPersonal()).isPresent()) {
            throw new RuntimeException("Ya existe una persona con el mail personal: " + personaDTO.getMailPersonal());
        }

        // Validar que el mail institucional sea único
        if (personaDTO.getMailInstitucional() != null &&
                personaRepository.findByMailInstitucional(personaDTO.getMailInstitucional()).isPresent()) {
            throw new RuntimeException("Ya existe una persona con el mail institucional: " + personaDTO.getMailInstitucional());
        }

        Persona persona = convertToEntity(personaDTO);
        Persona saved = personaRepository.save(persona);
        return convertToDto(saved);
    }

    @Override
    public PersonaDTO updatePersona(Long id, PersonaDTO personaDTO) throws RuntimeException {
        Persona existingPersona = personaRepository.findById(id).orElse(null);
        if (existingPersona == null) {
            throw new RuntimeException("Persona no encontrada con ID: " + id);
        }

        // Validar que la identificación sea única (excepto para la misma persona)
        if (personaDTO.getIdentificacion() != null &&
                !personaDTO.getIdentificacion().equals(existingPersona.getIdentificacion())) {
            if (existsByIdentificacion(personaDTO.getIdentificacion())) {
                throw new RuntimeException("Ya existe una persona con la identificación: " + personaDTO.getIdentificacion());
            }
        }

        // Validar que el mail personal sea único (excepto para la misma persona)
        if (personaDTO.getMailPersonal() != null &&
                !personaDTO.getMailPersonal().equals(existingPersona.getMailPersonal())) {
            if (personaRepository.findByMailPersonal(personaDTO.getMailPersonal()).isPresent()) {
                throw new RuntimeException("Ya existe una persona con el mail personal: " + personaDTO.getMailPersonal());
            }
        }

        // Validar que el mail institucional sea único (excepto para la misma persona)
        if (personaDTO.getMailInstitucional() != null &&
                !personaDTO.getMailInstitucional().equals(existingPersona.getMailInstitucional())) {
            if (personaRepository.findByMailInstitucional(personaDTO.getMailInstitucional()).isPresent()) {
                throw new RuntimeException("Ya existe una persona con el mail institucional: " + personaDTO.getMailInstitucional());
            }
        }

        existingPersona.setTipoIdentificacion(personaDTO.getTipoIdentificacion());
        existingPersona.setIdentificacion(personaDTO.getIdentificacion());
        existingPersona.setPrimerApellido(personaDTO.getPrimerApellido());
        existingPersona.setSegundoApellido(personaDTO.getSegundoApellido());
        existingPersona.setNombres(personaDTO.getNombres());
        existingPersona.setMailPersonal(personaDTO.getMailPersonal());
        existingPersona.setMailInstitucional(personaDTO.getMailInstitucional());
        existingPersona.setTelefono(personaDTO.getTelefono());
        existingPersona.setCelular(personaDTO.getCelular());
        existingPersona.setOtroCelular(personaDTO.getOtroCelular());
        existingPersona.setCargo(personaDTO.getCargo());

        Persona updated = personaRepository.save(existingPersona);
        return convertToDto(updated);
    }

    @Override
    public void deletePersona(Long id) {
        if (!personaRepository.existsById(id)) {
            throw new RuntimeException("Persona no encontrada con ID: " + id);
        }
        personaRepository.deleteById(id);
    }
    @Override
    public PersonaDTO getPersonaByIdentificacion(String identificacion) {
        return personaRepository.findByIdentificacion(identificacion)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public boolean existsByIdentificacion(String identificacion) {
        return personaRepository.findByIdentificacion(identificacion).isPresent();
    }

    private PersonaDTO convertToDto(Persona persona) {
        return PersonaDTO.builder()
                .id(persona.getId())
                .tipoIdentificacion(persona.getTipoIdentificacion())
                .identificacion(persona.getIdentificacion())
                .primerApellido(persona.getPrimerApellido())
                .segundoApellido(persona.getSegundoApellido())
                .nombres(persona.getNombres())
                .mailPersonal(persona.getMailPersonal())
                .mailInstitucional(persona.getMailInstitucional())
                .telefono(persona.getTelefono())
                .celular(persona.getCelular())
                .otroCelular(persona.getOtroCelular())
                .cargo(persona.getCargo())
                .build();
    }

    private Persona convertToEntity(PersonaDTO dto) {
        return Persona.builder()
                .id(dto.getId())
                .tipoIdentificacion(dto.getTipoIdentificacion())
                .identificacion(dto.getIdentificacion())
                .primerApellido(dto.getPrimerApellido())
                .segundoApellido(dto.getSegundoApellido())
                .nombres(dto.getNombres())
                .mailPersonal(dto.getMailPersonal())
                .mailInstitucional(dto.getMailInstitucional())
                .telefono(dto.getTelefono())
                .celular(dto.getCelular())
                .otroCelular(dto.getOtroCelular())
                .cargo(dto.getCargo())
                .build();
    }
}