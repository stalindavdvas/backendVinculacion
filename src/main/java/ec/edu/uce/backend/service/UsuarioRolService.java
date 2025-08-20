package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.UsuarioRolDTO;
import java.util.List;

public interface UsuarioRolService {
    List<UsuarioRolDTO> getAllUsuarioRoles();
    UsuarioRolDTO getUsuarioRolById(Long id);
    List<UsuarioRolDTO> getUsuarioRolesByUsuarioId(Long usuarioId);
    List<UsuarioRolDTO> getUsuarioRolesByRolId(Long rolId);
    UsuarioRolDTO createUsuarioRol(UsuarioRolDTO usuarioRolDTO);
    UsuarioRolDTO updateUsuarioRol(Long id, UsuarioRolDTO usuarioRolDTO);
    void deleteUsuarioRol(Long id);
    List<UsuarioRolDTO> getUsuarioRolesByUsuario(Long usuarioId);
}