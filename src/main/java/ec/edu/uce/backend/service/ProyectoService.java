package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.ProyectoDTO;
import java.util.List;

public interface ProyectoService {
    List<ProyectoDTO> getAllProyectos();
    ProyectoDTO getProyectoById(Long id);
    List<ProyectoDTO> getProyectosByCreatedBy(Long createdBy);
    List<ProyectoDTO> getProyectosByEstado(Integer estado);
    List<ProyectoDTO> getProyectosByTipoDisciplina(Integer tipoDisciplina);
    List<ProyectoDTO> getProyectosByCodigo(String codigo);
    ProyectoDTO createProyecto(ProyectoDTO proyectoDTO);
    ProyectoDTO updateProyecto(Long id, ProyectoDTO proyectoDTO);
    void deleteProyecto(Long id);
}