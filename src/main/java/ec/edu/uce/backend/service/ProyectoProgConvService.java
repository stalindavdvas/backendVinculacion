package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.ProyectoProgConvDTO;
import java.util.List;

public interface ProyectoProgConvService {
    List<ProyectoProgConvDTO> getAllProyectoProgConvs();
    ProyectoProgConvDTO getProyectoProgConvById(Long id);
    List<ProyectoProgConvDTO> getProyectoProgConvsByProyectoId(Long proyectoId);
    List<ProyectoProgConvDTO> getProyectoProgConvsByProgramaId(Long programaId);
    List<ProyectoProgConvDTO> getProyectoProgConvsByConvenioId(Long convenioId);
    List<ProyectoProgConvDTO> getProyectoProgConvsByCreatedBy(Long createdBy);
    List<ProyectoProgConvDTO> getProyectoProgConvsByEstadoProceso(Integer estadoProceso);
    List<ProyectoProgConvDTO> getProyectoProgConvsByCarreraId(Long carreraId);
    List<ProyectoProgConvDTO> getProyectoProgConvsByPeriodoAcademicoId(Long periodoAcademicoId);
    ProyectoProgConvDTO createProyectoProgConv(ProyectoProgConvDTO proyectoProgConvDTO);
    ProyectoProgConvDTO updateProyectoProgConv(Long id, ProyectoProgConvDTO proyectoProgConvDTO);
    void deleteProyectoProgConv(Long id);
}