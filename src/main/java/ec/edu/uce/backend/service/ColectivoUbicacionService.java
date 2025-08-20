package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.ColectivoUbicacionDTO;
import java.util.List;

public interface ColectivoUbicacionService {
    List<ColectivoUbicacionDTO> getAllColectivoUbicaciones();
    ColectivoUbicacionDTO getColectivoUbicacionById(Long id);
    List<ColectivoUbicacionDTO> getColectivoUbicacionesByColectivoSocialId(Long colectivoSocialId);
    List<ColectivoUbicacionDTO> getColectivoUbicacionesByUbicacionId(Long ubicacionId);
    List<ColectivoUbicacionDTO> getColectivoUbicacionesByEstado(Integer estado);
    ColectivoUbicacionDTO createColectivoUbicacion(ColectivoUbicacionDTO colectivoUbicacionDTO);
    ColectivoUbicacionDTO updateColectivoUbicacion(Long id, ColectivoUbicacionDTO colectivoUbicacionDTO);
    void deleteColectivoUbicacion(Long id);
}