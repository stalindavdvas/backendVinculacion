package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.ProyectoProgConvDTO;
import ec.edu.uce.backend.entity.ProyectoProgConv;
import ec.edu.uce.backend.repository.ProyectoProgConvRepository;
import ec.edu.uce.backend.service.ProyectoProgConvService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProyectoProgConvServiceImpl implements ProyectoProgConvService {

    @Autowired
    private ProyectoProgConvRepository proyectoProgConvRepository;

    @Override
    public List<ProyectoProgConvDTO> getAllProyectoProgConvs() {
        return proyectoProgConvRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProyectoProgConvDTO getProyectoProgConvById(Long id) {
        return proyectoProgConvRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public List<ProyectoProgConvDTO> getProyectoProgConvsByProyectoId(Long proyectoId) {
        return proyectoProgConvRepository.findByProyectoId(proyectoId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProyectoProgConvDTO> getProyectoProgConvsByProgramaId(Long programaId) {
        return proyectoProgConvRepository.findByProgramaId(programaId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProyectoProgConvDTO> getProyectoProgConvsByConvenioId(Long convenioId) {
        return proyectoProgConvRepository.findByConvenioId(convenioId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProyectoProgConvDTO> getProyectoProgConvsByCreatedBy(Long createdBy) {
        return proyectoProgConvRepository.findByCreatedBy(createdBy).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProyectoProgConvDTO> getProyectoProgConvsByEstadoProceso(Integer estadoProceso) {
        return proyectoProgConvRepository.findByEstadoProceso(estadoProceso).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProyectoProgConvDTO> getProyectoProgConvsByCarreraId(Long carreraId) {
        return proyectoProgConvRepository.findByCarreraId(carreraId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProyectoProgConvDTO> getProyectoProgConvsByPeriodoAcademicoId(Long periodoAcademicoId) {
        return proyectoProgConvRepository.findByPeriodoAcademicoId(periodoAcademicoId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProyectoProgConvDTO createProyectoProgConv(ProyectoProgConvDTO proyectoProgConvDTO) {
        ProyectoProgConv proyectoProgConv = convertToEntity(proyectoProgConvDTO);
        ProyectoProgConv saved = proyectoProgConvRepository.save(proyectoProgConv);
        return convertToDto(saved);
    }

    @Override
    public ProyectoProgConvDTO updateProyectoProgConv(Long id, ProyectoProgConvDTO proyectoProgConvDTO) {
        ProyectoProgConv proyectoProgConv = proyectoProgConvRepository.findById(id).orElse(null);
        if (proyectoProgConv != null) {
            proyectoProgConv.setTipo(proyectoProgConvDTO.getTipo());
            proyectoProgConv.setProyectoId(proyectoProgConvDTO.getProyectoId());
            proyectoProgConv.setProgramaId(proyectoProgConvDTO.getProgramaId());
            proyectoProgConv.setConvenioId(proyectoProgConvDTO.getConvenioId());
            proyectoProgConv.setCreatedBy(proyectoProgConvDTO.getCreatedBy());
            proyectoProgConv.setEstadoProceso(proyectoProgConvDTO.getEstadoProceso());
            proyectoProgConv.setCarreraId(proyectoProgConvDTO.getCarreraId());
            proyectoProgConv.setPeriodoAcademicoId(proyectoProgConvDTO.getPeriodoAcademicoId());
            proyectoProgConv.setArchivoCronograma(proyectoProgConvDTO.getArchivoCronograma());

            ProyectoProgConv updated = proyectoProgConvRepository.save(proyectoProgConv);
            return convertToDto(updated);
        }
        return null;
    }

    @Override
    public void deleteProyectoProgConv(Long id) {
        proyectoProgConvRepository.deleteById(id);
    }

    private ProyectoProgConvDTO convertToDto(ProyectoProgConv proyectoProgConv) {
        return ProyectoProgConvDTO.builder()
                .id(proyectoProgConv.getId())
                .tipo(proyectoProgConv.getTipo())
                .proyectoId(proyectoProgConv.getProyectoId())
                .programaId(proyectoProgConv.getProgramaId())
                .convenioId(proyectoProgConv.getConvenioId())
                .createdBy(proyectoProgConv.getCreatedBy())
                .estadoProceso(proyectoProgConv.getEstadoProceso())
                .carreraId(proyectoProgConv.getCarreraId())
                .periodoAcademicoId(proyectoProgConv.getPeriodoAcademicoId())
                .archivoCronograma(proyectoProgConv.getArchivoCronograma())
                .build();
    }

    private ProyectoProgConv convertToEntity(ProyectoProgConvDTO dto) {
        return ProyectoProgConv.builder()
                .id(dto.getId())
                .tipo(dto.getTipo())
                .proyectoId(dto.getProyectoId())
                .programaId(dto.getProgramaId())
                .convenioId(dto.getConvenioId())
                .createdBy(dto.getCreatedBy())
                .estadoProceso(dto.getEstadoProceso())
                .carreraId(dto.getCarreraId())
                .periodoAcademicoId(dto.getPeriodoAcademicoId())
                .archivoCronograma(dto.getArchivoCronograma())
                .build();
    }
}