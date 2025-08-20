package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.ProgramaDTO;
import ec.edu.uce.backend.entity.Programa;
import ec.edu.uce.backend.repository.ProgramaRepository;
import ec.edu.uce.backend.service.ProgramaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProgramaServiceImpl implements ProgramaService {

    @Autowired
    private ProgramaRepository programaRepository;

    @Override
    public List<ProgramaDTO> getAllProgramas() {
        return programaRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProgramaDTO getProgramaById(Long id) {
        return programaRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public List<ProgramaDTO> getProgramasByCreatedBy(Long createdBy) {
        return programaRepository.findByCreatedBy(createdBy).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProgramaDTO> getProgramasByEstado(Integer estado) {
        return programaRepository.findByEstado(estado).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProgramaDTO> getProgramasByNombre(String nombre) {
        return programaRepository.findByNombreContaining(nombre).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProgramaDTO> getProgramasByCoordinadorDocenteId(Long coordinadorDocenteId) {
        return programaRepository.findByCoordinadorDocenteId(coordinadorDocenteId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProgramaDTO createPrograma(ProgramaDTO programaDTO) {
        Programa programa = convertToEntity(programaDTO);
        Programa saved = programaRepository.save(programa);
        return convertToDto(saved);
    }

    @Override
    public ProgramaDTO updatePrograma(Long id, ProgramaDTO programaDTO) {
        Programa programa = programaRepository.findById(id).orElse(null);
        if (programa != null) {
            programa.setNombre(programaDTO.getNombre());
            programa.setCreatedBy(programaDTO.getCreatedBy());
            programa.setCoordinadorDocenteId(programaDTO.getCoordinadorDocenteId());
            programa.setEstado(programaDTO.getEstado());
            programa.setFechaInicio(programaDTO.getFechaInicio());
            programa.setFechaFin(programaDTO.getFechaFin());
            programa.setObjetivoGeneral(programaDTO.getObjetivoGeneral());
            programa.setObjetivoEspecifico(programaDTO.getObjetivoEspecifico());
            programa.setBeneficiariosDirectos(programaDTO.getBeneficiariosDirectos());
            programa.setBeneficiariosIndirectos(programaDTO.getBeneficiariosIndirectos());
            programa.setAlcanceTerritorial(programaDTO.getAlcanceTerritorial());
            programa.setPresupuestoAnual(programaDTO.getPresupuestoAnual());
            programa.setPresupuestoPeriodo(programaDTO.getPresupuestoPeriodo());

            Programa updated = programaRepository.save(programa);
            return convertToDto(updated);
        }
        return null;
    }

    @Override
    public void deletePrograma(Long id) {
        programaRepository.deleteById(id);
    }

    private ProgramaDTO convertToDto(Programa programa) {
        return ProgramaDTO.builder()
                .id(programa.getId())
                .nombre(programa.getNombre())
                .createdBy(programa.getCreatedBy())
                .coordinadorDocenteId(programa.getCoordinadorDocenteId())
                .estado(programa.getEstado())
                .fechaInicio(programa.getFechaInicio())
                .fechaFin(programa.getFechaFin())
                .objetivoGeneral(programa.getObjetivoGeneral())
                .objetivoEspecifico(programa.getObjetivoEspecifico())
                .beneficiariosDirectos(programa.getBeneficiariosDirectos())
                .beneficiariosIndirectos(programa.getBeneficiariosIndirectos())
                .alcanceTerritorial(programa.getAlcanceTerritorial())
                .presupuestoAnual(programa.getPresupuestoAnual())
                .presupuestoPeriodo(programa.getPresupuestoPeriodo())
                .build();
    }

    private Programa convertToEntity(ProgramaDTO dto) {
        return Programa.builder()
                .id(dto.getId())
                .nombre(dto.getNombre())
                .createdBy(dto.getCreatedBy())
                .coordinadorDocenteId(dto.getCoordinadorDocenteId())
                .estado(dto.getEstado())
                .fechaInicio(dto.getFechaInicio())
                .fechaFin(dto.getFechaFin())
                .objetivoGeneral(dto.getObjetivoGeneral())
                .objetivoEspecifico(dto.getObjetivoEspecifico())
                .beneficiariosDirectos(dto.getBeneficiariosDirectos())
                .beneficiariosIndirectos(dto.getBeneficiariosIndirectos())
                .alcanceTerritorial(dto.getAlcanceTerritorial())
                .presupuestoAnual(dto.getPresupuestoAnual())
                .presupuestoPeriodo(dto.getPresupuestoPeriodo())
                .build();
    }
}