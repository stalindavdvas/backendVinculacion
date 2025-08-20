package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.PeriodoAcademicoDTO;
import ec.edu.uce.backend.entity.PeriodoAcademico;
import ec.edu.uce.backend.repository.PeriodoAcademicoRepository;
import ec.edu.uce.backend.service.PeriodoAcademicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PeriodoAcademicoServiceImpl implements PeriodoAcademicoService {

    @Autowired
    private PeriodoAcademicoRepository periodoAcademicoRepository;

    @Override
    public List<PeriodoAcademicoDTO> getAllPeriodos() {
        return periodoAcademicoRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public PeriodoAcademicoDTO getPeriodoById(Long id) {
        return periodoAcademicoRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public List<PeriodoAcademicoDTO> getPeriodosByEstado(Integer estado) {
        return periodoAcademicoRepository.findByEstado(estado).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<PeriodoAcademicoDTO> getPeriodosByDescripcion(String descripcion) {
        return periodoAcademicoRepository.findByDescripcionContaining(descripcion).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public PeriodoAcademicoDTO createPeriodo(PeriodoAcademicoDTO periodoDTO) {
        PeriodoAcademico periodo = convertToEntity(periodoDTO);
        PeriodoAcademico saved = periodoAcademicoRepository.save(periodo);
        return convertToDto(saved);
    }

    @Override
    public PeriodoAcademicoDTO updatePeriodo(Long id, PeriodoAcademicoDTO periodoDTO) {
        PeriodoAcademico periodo = periodoAcademicoRepository.findById(id).orElse(null);
        if (periodo != null) {
            periodo.setDescripcion(periodoDTO.getDescripcion());
            periodo.setEstado(periodoDTO.getEstado());

            PeriodoAcademico updated = periodoAcademicoRepository.save(periodo);
            return convertToDto(updated);
        }
        return null;
    }

    @Override
    public void deletePeriodo(Long id) {
        periodoAcademicoRepository.deleteById(id);
    }

    private PeriodoAcademicoDTO convertToDto(PeriodoAcademico periodo) {
        return PeriodoAcademicoDTO.builder()
                .id(periodo.getId())
                .descripcion(periodo.getDescripcion())
                .estado(periodo.getEstado())
                .build();
    }

    private PeriodoAcademico convertToEntity(PeriodoAcademicoDTO dto) {
        return PeriodoAcademico.builder()
                .id(dto.getId())
                .descripcion(dto.getDescripcion())
                .estado(dto.getEstado())
                .build();
    }
}