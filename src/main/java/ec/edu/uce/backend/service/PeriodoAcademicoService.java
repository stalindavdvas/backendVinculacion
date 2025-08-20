package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.PeriodoAcademicoDTO;
import java.util.List;

public interface PeriodoAcademicoService {
    List<PeriodoAcademicoDTO> getAllPeriodos();
    PeriodoAcademicoDTO getPeriodoById(Long id);
    List<PeriodoAcademicoDTO> getPeriodosByEstado(Integer estado);
    List<PeriodoAcademicoDTO> getPeriodosByDescripcion(String descripcion);
    PeriodoAcademicoDTO createPeriodo(PeriodoAcademicoDTO periodoDTO);
    PeriodoAcademicoDTO updatePeriodo(Long id, PeriodoAcademicoDTO periodoDTO);
    void deletePeriodo(Long id);
}