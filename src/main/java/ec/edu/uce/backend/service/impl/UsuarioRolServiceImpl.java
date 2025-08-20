package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.UsuarioRolDTO;
import ec.edu.uce.backend.entity.Usuario;
import ec.edu.uce.backend.entity.Rol;
import ec.edu.uce.backend.entity.UsuarioRol;
import ec.edu.uce.backend.repository.UsuarioRepository;
import ec.edu.uce.backend.repository.RolRepository;
import ec.edu.uce.backend.repository.UsuarioRolRepository;
import ec.edu.uce.backend.service.UsuarioRolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioRolServiceImpl implements UsuarioRolService {

    @Autowired
    private UsuarioRolRepository usuarioRolRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RolRepository rolRepository;

    @Override
    public List<UsuarioRolDTO> getAllUsuarioRoles() {
        return usuarioRolRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public UsuarioRolDTO getUsuarioRolById(Long id) {
        return usuarioRolRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public List<UsuarioRolDTO> getUsuarioRolesByUsuarioId(Long usuarioId) {
        return usuarioRolRepository.findByUsuarioId(usuarioId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<UsuarioRolDTO> getUsuarioRolesByRolId(Long rolId) {
        return usuarioRolRepository.findByRolId(rolId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public UsuarioRolDTO createUsuarioRol(UsuarioRolDTO usuarioRolDTO) {
        UsuarioRol usuarioRol = convertToEntity(usuarioRolDTO);
        UsuarioRol saved = usuarioRolRepository.save(usuarioRol);
        return convertToDto(saved);
    }

    @Override
    public UsuarioRolDTO updateUsuarioRol(Long id, UsuarioRolDTO usuarioRolDTO) {
        UsuarioRol usuarioRol = usuarioRolRepository.findById(id).orElse(null);
        if (usuarioRol != null) {
            // Actualizar relación con Usuario
            if (usuarioRolDTO.getUsuarioId() != null) {
                Usuario usuario = usuarioRepository.findById(usuarioRolDTO.getUsuarioId()).orElse(null);
                usuarioRol.setUsuario(usuario);
            }

            // Actualizar relación con Rol
            if (usuarioRolDTO.getRolId() != null) {
                Rol rol = rolRepository.findById(usuarioRolDTO.getRolId()).orElse(null);
                usuarioRol.setRol(rol);
            }

            UsuarioRol updated = usuarioRolRepository.save(usuarioRol);
            return convertToDto(updated);
        }
        return null;
    }

    @Override
    public void deleteUsuarioRol(Long id) {
        usuarioRolRepository.deleteById(id);
    }

    @Override
    public List<UsuarioRolDTO> getUsuarioRolesByUsuario(Long usuarioId) {
        Usuario usuario = usuarioRepository.findById(usuarioId).orElse(null);
        if (usuario != null) {
            return usuarioRolRepository.findByUsuario(usuario).stream()
                    .map(this::convertToDto)
                    .collect(Collectors.toList());
        }
        return List.of();
    }

    private UsuarioRolDTO convertToDto(UsuarioRol usuarioRol) {
        return UsuarioRolDTO.builder()
                .id(usuarioRol.getId())
                .usuarioId(usuarioRol.getUsuario() != null ? usuarioRol.getUsuario().getId() : null)
                .rolId(usuarioRol.getRol() != null ? usuarioRol.getRol().getId() : null)
                .build();
    }

    private UsuarioRol convertToEntity(UsuarioRolDTO dto) {
        UsuarioRol usuarioRol = UsuarioRol.builder()
                .id(dto.getId())
                .build();

        // Establecer relación con Usuario
        if (dto.getUsuarioId() != null) {
            Usuario usuario = usuarioRepository.findById(dto.getUsuarioId()).orElse(null);
            usuarioRol.setUsuario(usuario);
        }

        // Establecer relación con Rol
        if (dto.getRolId() != null) {
            Rol rol = rolRepository.findById(dto.getRolId()).orElse(null);
            usuarioRol.setRol(rol);
        }

        return usuarioRol;
    }
}