package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.DependenciaDTO;
import java.util.List;

public interface DependenciaService {
    List<DependenciaDTO> getAllDependencias();
    DependenciaDTO getDependenciaById(Long id);
    List<DependenciaDTO> getDependenciasByDescripcion(String descripcion);
    DependenciaDTO getDependenciaByDescripcion(String descripcion);
    DependenciaDTO createDependencia(DependenciaDTO dependenciaDTO);
    DependenciaDTO updateDependencia(Long id, DependenciaDTO dependenciaDTO);
    void deleteDependencia(Long id);
}