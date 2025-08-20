package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.ImpactoDTO;
import java.util.List;

public interface ImpactoService {
    List<ImpactoDTO> getAllImpactos();
    ImpactoDTO getImpactoById(Long id);
    List<ImpactoDTO> getImpactosByTipo(Integer tipo);
    List<ImpactoDTO> getImpactosByDescripcion(String descripcion);
    ImpactoDTO createImpacto(ImpactoDTO impactoDTO);
    ImpactoDTO updateImpacto(Long id, ImpactoDTO impactoDTO);
    void deleteImpacto(Long id);
}