package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.ProyectoDTO;
import ec.edu.uce.backend.entity.Proyecto;
import ec.edu.uce.backend.repository.ProyectoRepository;
import ec.edu.uce.backend.service.ProyectoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProyectoServiceImpl implements ProyectoService {

    @Autowired
    private ProyectoRepository proyectoRepository;

    @Override
    public List<ProyectoDTO> getAllProyectos() {
        return proyectoRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProyectoDTO getProyectoById(Long id) {
        return proyectoRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public List<ProyectoDTO> getProyectosByCreatedBy(Long createdBy) {
        return proyectoRepository.findByCreatedBy(createdBy).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProyectoDTO> getProyectosByEstado(Integer estado) {
        return proyectoRepository.findByEstado(estado).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProyectoDTO> getProyectosByTipoDisciplina(Integer tipoDisciplina) {
        return proyectoRepository.findByTipoDisciplina(tipoDisciplina).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProyectoDTO> getProyectosByCodigo(String codigo) {
        return proyectoRepository.findByCodigoContaining(codigo).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProyectoDTO createProyecto(ProyectoDTO proyectoDTO) {
        Proyecto proyecto = convertToEntity(proyectoDTO);
        Proyecto saved = proyectoRepository.save(proyecto);
        return convertToDto(saved);
    }

    @Override
    public ProyectoDTO updateProyecto(Long id, ProyectoDTO proyectoDTO) {
        Proyecto proyecto = proyectoRepository.findById(id).orElse(null);
        if (proyecto != null) {
            proyecto.setCreatedBy(proyectoDTO.getCreatedBy());
            proyecto.setEstado(proyectoDTO.getEstado());
            proyecto.setTipoDisciplina(proyectoDTO.getTipoDisciplina());
            proyecto.setArchivoLevantamientoLineaBase(proyectoDTO.getArchivoLevantamientoLineaBase());
            proyecto.setArchivoAprobacion(proyectoDTO.getArchivoAprobacion());
            proyecto.setCodigo(proyectoDTO.getCodigo());
            proyecto.setNombre(proyectoDTO.getNombre());
            proyecto.setObjetivoGeneral(proyectoDTO.getObjetivoGeneral());
            proyecto.setObjetivoEspecifico(proyectoDTO.getObjetivoEspecifico());
            proyecto.setTipoLineaInvestigacion(proyectoDTO.getTipoLineaInvestigacion());
            proyecto.setFechaInicio(proyectoDTO.getFechaInicio());
            proyecto.setFechaFin(proyectoDTO.getFechaFin());
            proyecto.setResponsableProyectoId(proyectoDTO.getResponsableProyectoId());
            proyecto.setDetallado(proyectoDTO.getDetallado());
            proyecto.setAlcanceTerritorial(proyectoDTO.getAlcanceTerritorial());
            proyecto.setImpactoSocial(proyectoDTO.getImpactoSocial());
            proyecto.setImpactoCientifico(proyectoDTO.getImpactoCientifico());
            proyecto.setImpactoEconomico(proyectoDTO.getImpactoEconomico());
            proyecto.setImpactoPolitico(proyectoDTO.getImpactoPolitico());
            proyecto.setImpactoAmbiental(proyectoDTO.getImpactoAmbiental());
            proyecto.setImpactoOtros(proyectoDTO.getImpactoOtros());
            proyecto.setFuenteFinanciamiento(proyectoDTO.getFuenteFinanciamiento());
            proyecto.setDescripcionActividad(proyectoDTO.getDescripcionActividad());
            proyecto.setFuenteFinanciamientoId(proyectoDTO.getFuenteFinanciamientoId());
            proyecto.setParametroCumplimientoId(proyectoDTO.getParametroCumplimientoId());
            proyecto.setCodigoCup(proyectoDTO.getCodigoCup());
            proyecto.setGrupoGasto(proyectoDTO.getGrupoGasto());
            proyecto.setItem(proyectoDTO.getItem());
            proyecto.setPresupuestoAnio(proyectoDTO.getPresupuestoAnio());
            proyecto.setArchivoPresupuesto(proyectoDTO.getArchivoPresupuesto());
            proyecto.setPresupuestoSemestral(proyectoDTO.getPresupuestoSemestral());

            Proyecto updated = proyectoRepository.save(proyecto);
            return convertToDto(updated);
        }
        return null;
    }

    @Override
    public void deleteProyecto(Long id) {
        proyectoRepository.deleteById(id);
    }

    private ProyectoDTO convertToDto(Proyecto proyecto) {
        return ProyectoDTO.builder()
                .id(proyecto.getId())
                .createdBy(proyecto.getCreatedBy())
                .estado(proyecto.getEstado())
                .tipoDisciplina(proyecto.getTipoDisciplina())
                .archivoLevantamientoLineaBase(proyecto.getArchivoLevantamientoLineaBase())
                .archivoAprobacion(proyecto.getArchivoAprobacion())
                .codigo(proyecto.getCodigo())
                .nombre(proyecto.getNombre())
                .objetivoGeneral(proyecto.getObjetivoGeneral())
                .objetivoEspecifico(proyecto.getObjetivoEspecifico())
                .tipoLineaInvestigacion(proyecto.getTipoLineaInvestigacion())
                .fechaInicio(proyecto.getFechaInicio())
                .fechaFin(proyecto.getFechaFin())
                .responsableProyectoId(proyecto.getResponsableProyectoId())
                .detallado(proyecto.getDetallado())
                .alcanceTerritorial(proyecto.getAlcanceTerritorial())
                .impactoSocial(proyecto.getImpactoSocial())
                .impactoCientifico(proyecto.getImpactoCientifico())
                .impactoEconomico(proyecto.getImpactoEconomico())
                .impactoPolitico(proyecto.getImpactoPolitico())
                .impactoAmbiental(proyecto.getImpactoAmbiental())
                .impactoOtros(proyecto.getImpactoOtros())
                .fuenteFinanciamiento(proyecto.getFuenteFinanciamiento())
                .descripcionActividad(proyecto.getDescripcionActividad())
                .fuenteFinanciamientoId(proyecto.getFuenteFinanciamientoId())
                .parametroCumplimientoId(proyecto.getParametroCumplimientoId())
                .codigoCup(proyecto.getCodigoCup())
                .grupoGasto(proyecto.getGrupoGasto())
                .item(proyecto.getItem())
                .presupuestoAnio(proyecto.getPresupuestoAnio())
                .archivoPresupuesto(proyecto.getArchivoPresupuesto())
                .presupuestoSemestral(proyecto.getPresupuestoSemestral())
                .build();
    }

    private Proyecto convertToEntity(ProyectoDTO dto) {
        return Proyecto.builder()
                .id(dto.getId())
                .createdBy(dto.getCreatedBy())
                .estado(dto.getEstado())
                .tipoDisciplina(dto.getTipoDisciplina())
                .archivoLevantamientoLineaBase(dto.getArchivoLevantamientoLineaBase())
                .archivoAprobacion(dto.getArchivoAprobacion())
                .codigo(dto.getCodigo())
                .nombre(dto.getNombre())
                .objetivoGeneral(dto.getObjetivoGeneral())
                .objetivoEspecifico(dto.getObjetivoEspecifico())
                .tipoLineaInvestigacion(dto.getTipoLineaInvestigacion())
                .fechaInicio(dto.getFechaInicio())
                .fechaFin(dto.getFechaFin())
                .responsableProyectoId(dto.getResponsableProyectoId())
                .detallado(dto.getDetallado())
                .alcanceTerritorial(dto.getAlcanceTerritorial())
                .impactoSocial(dto.getImpactoSocial())
                .impactoCientifico(dto.getImpactoCientifico())
                .impactoEconomico(dto.getImpactoEconomico())
                .impactoPolitico(dto.getImpactoPolitico())
                .impactoAmbiental(dto.getImpactoAmbiental())
                .impactoOtros(dto.getImpactoOtros())
                .fuenteFinanciamiento(dto.getFuenteFinanciamiento())
                .descripcionActividad(dto.getDescripcionActividad())
                .fuenteFinanciamientoId(dto.getFuenteFinanciamientoId())
                .parametroCumplimientoId(dto.getParametroCumplimientoId())
                .codigoCup(dto.getCodigoCup())
                .grupoGasto(dto.getGrupoGasto())
                .item(dto.getItem())
                .presupuestoAnio(dto.getPresupuestoAnio())
                .archivoPresupuesto(dto.getArchivoPresupuesto())
                .presupuestoSemestral(dto.getPresupuestoSemestral())
                .build();
    }
}