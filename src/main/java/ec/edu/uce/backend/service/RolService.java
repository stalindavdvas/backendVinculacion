package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.RolDTO;
import java.util.List;

public interface RolService {
    List<RolDTO> getAllRoles();
    RolDTO getRolById(Long id);
    RolDTO createRol(RolDTO rolDTO);
    RolDTO updateRol(Long id, RolDTO rolDTO);
    void deleteRol(Long id);
}