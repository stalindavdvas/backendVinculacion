package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.DependenciaDTO;
import ec.edu.uce.backend.entity.Dependencia;
import ec.edu.uce.backend.repository.DependenciaRepository;
import ec.edu.uce.backend.service.DependenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DependenciaServiceImpl implements DependenciaService {

    @Autowired
    private DependenciaRepository dependenciaRepository;

    @Override
    public List<DependenciaDTO> getAllDependencias() {
        return dependenciaRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public DependenciaDTO getDependenciaById(Long id) {
        return dependenciaRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public List<DependenciaDTO> getDependenciasByDescripcion(String descripcion) {
        return dependenciaRepository.findByDescripcionContaining(descripcion).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public DependenciaDTO getDependenciaByDescripcion(String descripcion) {
        return dependenciaRepository.findByDescripcion(descripcion)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public DependenciaDTO createDependencia(DependenciaDTO dependenciaDTO) {
        Dependencia dependencia = convertToEntity(dependenciaDTO);
        Dependencia saved = dependenciaRepository.save(dependencia);
        return convertToDto(saved);
    }

    @Override
    public DependenciaDTO updateDependencia(Long id, DependenciaDTO dependenciaDTO) {
        Dependencia dependencia = dependenciaRepository.findById(id).orElse(null);
        if (dependencia != null) {
            dependencia.setDescripcion(dependenciaDTO.getDescripcion());

            Dependencia updated = dependenciaRepository.save(dependencia);
            return convertToDto(updated);
        }
        return null;
    }

    @Override
    public void deleteDependencia(Long id) {
        dependenciaRepository.deleteById(id);
    }

    private DependenciaDTO convertToDto(Dependencia dependencia) {
        return DependenciaDTO.builder()
                .id(dependencia.getId())
                .descripcion(dependencia.getDescripcion())
                .build();
    }

    private Dependencia convertToEntity(DependenciaDTO dto) {
        return Dependencia.builder()
                .id(dto.getId())
                .descripcion(dto.getDescripcion())
                .build();
    }
}