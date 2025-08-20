package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.ParametroCumplimientoDTO;
import java.util.List;

public interface ParametroCumplimientoService {
    List<ParametroCumplimientoDTO> getAllParametros();
    ParametroCumplimientoDTO getParametroById(Long id);
    List<ParametroCumplimientoDTO> getParametrosByDescripcion(String descripcion);
    ParametroCumplimientoDTO getParametroByDescripcion(String descripcion);
    ParametroCumplimientoDTO createParametro(ParametroCumplimientoDTO parametroDTO);
    ParametroCumplimientoDTO updateParametro(Long id, ParametroCumplimientoDTO parametroDTO);
    void deleteParametro(Long id);
}