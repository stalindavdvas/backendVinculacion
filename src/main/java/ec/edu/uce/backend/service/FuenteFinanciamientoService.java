package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.FuenteFinanciamientoDTO;
import java.util.List;

public interface FuenteFinanciamientoService {
    List<FuenteFinanciamientoDTO> getAllFuentes();
    FuenteFinanciamientoDTO getFuenteById(Long id);
    List<FuenteFinanciamientoDTO> getFuentesByDescripcion(String descripcion);
    FuenteFinanciamientoDTO getFuenteByDescripcion(String descripcion);
    FuenteFinanciamientoDTO createFuente(FuenteFinanciamientoDTO fuenteDTO);
    FuenteFinanciamientoDTO updateFuente(Long id, FuenteFinanciamientoDTO fuenteDTO);
    void deleteFuente(Long id);
}