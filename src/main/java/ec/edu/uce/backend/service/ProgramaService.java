package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.ProgramaDTO;
import java.util.List;

public interface ProgramaService {
    List<ProgramaDTO> getAllProgramas();
    ProgramaDTO getProgramaById(Long id);
    List<ProgramaDTO> getProgramasByCreatedBy(Long createdBy);
    List<ProgramaDTO> getProgramasByEstado(Integer estado);
    List<ProgramaDTO> getProgramasByNombre(String nombre);
    List<ProgramaDTO> getProgramasByCoordinadorDocenteId(Long coordinadorDocenteId);
    ProgramaDTO createPrograma(ProgramaDTO programaDTO);
    ProgramaDTO updatePrograma(Long id, ProgramaDTO programaDTO);
    void deletePrograma(Long id);
}