package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.RolDTO;
import ec.edu.uce.backend.entity.Rol;
import ec.edu.uce.backend.repository.RolRepository;
import ec.edu.uce.backend.service.RolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RolServiceImpl implements RolService {

    @Autowired
    private RolRepository rolRepository;

    @Override
    public List<RolDTO> getAllRoles() {
        return rolRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public RolDTO getRolById(Long id) {
        return rolRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public RolDTO createRol(RolDTO rolDTO) {
        Rol rol = convertToEntity(rolDTO);
        Rol saved = rolRepository.save(rol);
        return convertToDto(saved);
    }

    @Override
    public RolDTO updateRol(Long id, RolDTO rolDTO) {
        Rol rol = rolRepository.findById(id).orElse(null);
        if (rol != null) {
            rol.setDescripcion(rolDTO.getDescripcion());
            Rol updated = rolRepository.save(rol);
            return convertToDto(updated);
        }
        return null;
    }

    @Override
    public void deleteRol(Long id) {
        rolRepository.deleteById(id);
    }

    private RolDTO convertToDto(Rol rol) {
        return RolDTO.builder()
                .id(rol.getId())
                .descripcion(rol.getDescripcion())
                .build();
    }

    private Rol convertToEntity(RolDTO dto) {
        return Rol.builder()
                .id(dto.getId())
                .descripcion(dto.getDescripcion())
                .build();
    }
}