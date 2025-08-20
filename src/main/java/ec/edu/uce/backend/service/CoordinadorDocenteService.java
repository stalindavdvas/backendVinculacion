package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.CoordinadorDocenteDTO;
import java.util.List;

public interface CoordinadorDocenteService {
    List<CoordinadorDocenteDTO> getAllCoordinadores();
    CoordinadorDocenteDTO getCoordinadorById(Long id);
    List<CoordinadorDocenteDTO> getCoordinadoresByPersonaId(Long personaId);
    List<CoordinadorDocenteDTO> getCoordinadoresByCarreraId(Long carreraId);
    CoordinadorDocenteDTO createCoordinador(CoordinadorDocenteDTO coordinadorDTO);
    CoordinadorDocenteDTO updateCoordinador(Long id, CoordinadorDocenteDTO coordinadorDTO);
    void deleteCoordinador(Long id);
}