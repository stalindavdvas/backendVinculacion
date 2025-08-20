package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.UsuarioDTO;
import ec.edu.uce.backend.entity.Persona;
import ec.edu.uce.backend.entity.Usuario;
import ec.edu.uce.backend.repository.PersonaRepository;
import ec.edu.uce.backend.repository.UsuarioRepository;
import ec.edu.uce.backend.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PersonaRepository personaRepository;

    @Autowired
    private PasswordEncoder passwordEncoder; // Inyectamos PasswordEncoder

    @Override
    public List<UsuarioDTO> getAllUsuarios() {
        return usuarioRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    @Override
    public List<UsuarioDTO> getAllUsuariosConPersona() {
        return usuarioRepository.findAll().stream()
                .map(this::convertToDtoConPersona)
                .collect(Collectors.toList());
    }

    @Override
    public UsuarioDTO getUsuarioById(Long id) {
        return usuarioRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }
    @Override
    public UsuarioDTO getUsuarioByIdConPersona(Long id) {
        return usuarioRepository.findById(id)
                .map(this::convertToDtoConPersona)
                .orElse(null);
    }

    @Override
    public UsuarioDTO createUsuario(UsuarioDTO usuarioDTO) {
        Usuario usuario = convertToEntity(usuarioDTO);
        // ENCRYPT PASSWORD WITH BCRYPT BEFORE SAVING
        if (usuarioDTO.getPassword() != null && !usuarioDTO.getPassword().isEmpty()) {
            String encodedPassword = passwordEncoder.encode(usuarioDTO.getPassword());
            usuario.setPassword(encodedPassword);
        }
        Usuario saved = usuarioRepository.save(usuario);
        return convertToDto(saved);
    }

    @Override
    public UsuarioDTO updateUsuario(Long id, UsuarioDTO usuarioDTO) {
        Usuario usuario = usuarioRepository.findById(id).orElse(null);
        if (usuario != null) {
            usuario.setIdentificacion(usuarioDTO.getIdentificacion());
            usuario.setNick(usuarioDTO.getNick());
           // usuario.setPassword(usuarioDTO.getPassword());
            usuario.setFechaCreacion(usuarioDTO.getFechaCreacion());
            usuario.setFechaCaducidad(usuarioDTO.getFechaCaducidad());
            usuario.setFechaCadPass(usuarioDTO.getFechaCadPass());
            usuario.setEstado(usuarioDTO.getEstado());
            usuario.setEstadoSesion(usuarioDTO.getEstadoSesion());
            usuario.setActiveDirectory(usuarioDTO.getActiveDirectory());
            usuario.setTiempoSesion(usuarioDTO.getTiempoSesion());
            usuario.setEstadoObservacion(usuarioDTO.getEstadoObservacion());
            usuario.setCreatedBy(usuarioDTO.getCreatedBy());

            // Actualizar relación con Persona
            if (usuarioDTO.getPersonaId() != null) {
                Persona persona = personaRepository.findById(usuarioDTO.getPersonaId()).orElse(null);
                usuario.setPersona(persona);
            }

            Usuario updated = usuarioRepository.save(usuario);
            return convertToDto(updated);
        }
        return null;
    }

    @Override
    public void deleteUsuario(Long id) {
        usuarioRepository.deleteById(id);
    }

    @Override
    public UsuarioDTO getUsuarioByNick(String nick) {
        return usuarioRepository.findByNick(nick)
                .map(this::convertToDto)
                .orElse(null);
    }
    @Override
    public UsuarioDTO getUsuarioByNickConPersona(String nick) {
        return usuarioRepository.findByNick(nick)
                .map(this::convertToDtoConPersona)
                .orElse(null);
    }


    private UsuarioDTO convertToDto(Usuario usuario) {
        return UsuarioDTO.builder()
                .id(usuario.getId())
                .personaId(usuario.getPersona() != null ? usuario.getPersona().getId() : null)
                .identificacion(usuario.getIdentificacion())
                .nick(usuario.getNick())
                .password(usuario.getPassword())
                .fechaCreacion(usuario.getFechaCreacion())
                .fechaCaducidad(usuario.getFechaCaducidad())
                .fechaCadPass(usuario.getFechaCadPass())
                .estado(usuario.getEstado())
                .estadoSesion(usuario.getEstadoSesion())
                .activeDirectory(usuario.getActiveDirectory())
                .tiempoSesion(usuario.getTiempoSesion())
                .estadoObservacion(usuario.getEstadoObservacion())
                .createdBy(usuario.getCreatedBy())
                .build();
    }

    private UsuarioDTO convertToDtoConPersona(Usuario usuario) {
        UsuarioDTO dto = UsuarioDTO.builder()
                .id(usuario.getId())
                .personaId(usuario.getPersona() != null ? usuario.getPersona().getId() : null)
                .identificacion(usuario.getIdentificacion())
                .nick(usuario.getNick())
                .password(usuario.getPassword())
                .fechaCreacion(usuario.getFechaCreacion())
                .fechaCaducidad(usuario.getFechaCaducidad())
                .fechaCadPass(usuario.getFechaCadPass())
                .estado(usuario.getEstado())
                .estadoSesion(usuario.getEstadoSesion())
                .activeDirectory(usuario.getActiveDirectory())
                .tiempoSesion(usuario.getTiempoSesion())
                .estadoObservacion(usuario.getEstadoObservacion())
                .createdBy(usuario.getCreatedBy())
                .build();

        // Agregar información de la persona si existe
        if (usuario.getPersona() != null) {
            Persona persona = usuario.getPersona();

            // Construir nombres completos
            StringBuilder nombresCompletos = new StringBuilder();
            if (persona.getNombres() != null && !persona.getNombres().isEmpty()) {
                nombresCompletos.append(persona.getNombres());
            }
            if (persona.getPrimerApellido() != null && !persona.getPrimerApellido().isEmpty()) {
                if (nombresCompletos.length() > 0) nombresCompletos.append(" ");
                nombresCompletos.append(persona.getPrimerApellido());
            }
            if (persona.getSegundoApellido() != null && !persona.getSegundoApellido().isEmpty()) {
                if (nombresCompletos.length() > 0) nombresCompletos.append(" ");
                nombresCompletos.append(persona.getSegundoApellido());
            }

            dto.setNombresCompletos(nombresCompletos.toString());
            dto.setMailInstitucional(persona.getMailInstitucional());
            dto.setCelular(persona.getCelular());
            dto.setCargo(persona.getCargo());
            dto.setTelefono(persona.getTelefono());
            dto.setOtroCelular(persona.getOtroCelular());
            dto.setMailPersonal(persona.getMailPersonal());
        }

        return dto;
    }


    private Usuario convertToEntity(UsuarioDTO dto) {
        Usuario usuario = Usuario.builder()
                .id(dto.getId())
                .identificacion(dto.getIdentificacion())
                .nick(dto.getNick())
                .password(dto.getPassword())
                .fechaCreacion(dto.getFechaCreacion())
                .fechaCaducidad(dto.getFechaCaducidad())
                .fechaCadPass(dto.getFechaCadPass())
                .estado(dto.getEstado())
                .estadoSesion(dto.getEstadoSesion())
                .activeDirectory(dto.getActiveDirectory())
                .tiempoSesion(dto.getTiempoSesion())
                .estadoObservacion(dto.getEstadoObservacion())
                .createdBy(dto.getCreatedBy())
                .build();

        // Establecer relación con Persona
        if (dto.getPersonaId() != null) {
            Persona persona = personaRepository.findById(dto.getPersonaId()).orElse(null);
            usuario.setPersona(persona);
        }

        return usuario;
    }
}