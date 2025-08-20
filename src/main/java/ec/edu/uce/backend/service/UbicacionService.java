package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.UbicacionDTO;
import java.util.List;

public interface UbicacionService {
    List<UbicacionDTO> getAllUbicaciones();
    UbicacionDTO getUbicacionById(Long id);
    List<UbicacionDTO> getUbicacionesByPadreId(Long padreId);
    UbicacionDTO createUbicacion(UbicacionDTO ubicacionDTO);
    UbicacionDTO updateUbicacion(Long id, UbicacionDTO ubicacionDTO);
    void deleteUbicacion(Long id);
}