package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.ColectivoUbicacionDTO;
import ec.edu.uce.backend.entity.ColectivoUbicacion;
import ec.edu.uce.backend.repository.ColectivoUbicacionRepository;
import ec.edu.uce.backend.service.ColectivoUbicacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ColectivoUbicacionServiceImpl implements ColectivoUbicacionService {

    @Autowired
    private ColectivoUbicacionRepository colectivoUbicacionRepository;

    @Override
    public List<ColectivoUbicacionDTO> getAllColectivoUbicaciones() {
        return colectivoUbicacionRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ColectivoUbicacionDTO getColectivoUbicacionById(Long id) {
        return colectivoUbicacionRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public List<ColectivoUbicacionDTO> getColectivoUbicacionesByColectivoSocialId(Long colectivoSocialId) {
        return colectivoUbicacionRepository.findByColectivoSocialId(colectivoSocialId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ColectivoUbicacionDTO> getColectivoUbicacionesByUbicacionId(Long ubicacionId) {
        return colectivoUbicacionRepository.findByUbicacionId(ubicacionId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ColectivoUbicacionDTO> getColectivoUbicacionesByEstado(Integer estado) {
        return colectivoUbicacionRepository.findByEstado(estado).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ColectivoUbicacionDTO createColectivoUbicacion(ColectivoUbicacionDTO colectivoUbicacionDTO) {
        ColectivoUbicacion colectivoUbicacion = convertToEntity(colectivoUbicacionDTO);
        ColectivoUbicacion saved = colectivoUbicacionRepository.save(colectivoUbicacion);
        return convertToDto(saved);
    }

    @Override
    public ColectivoUbicacionDTO updateColectivoUbicacion(Long id, ColectivoUbicacionDTO colectivoUbicacionDTO) {
        ColectivoUbicacion colectivoUbicacion = colectivoUbicacionRepository.findById(id).orElse(null);
        if (colectivoUbicacion != null) {
            colectivoUbicacion.setColectivoSocialId(colectivoUbicacionDTO.getColectivoSocialId());
            colectivoUbicacion.setUbicacionId(colectivoUbicacionDTO.getUbicacionId());
            colectivoUbicacion.setEstado(colectivoUbicacionDTO.getEstado());

            ColectivoUbicacion updated = colectivoUbicacionRepository.save(colectivoUbicacion);
            return convertToDto(updated);
        }
        return null;
    }

    @Override
    public void deleteColectivoUbicacion(Long id) {
        colectivoUbicacionRepository.deleteById(id);
    }

    private ColectivoUbicacionDTO convertToDto(ColectivoUbicacion colectivoUbicacion) {
        return ColectivoUbicacionDTO.builder()
                .id(colectivoUbicacion.getId())
                .colectivoSocialId(colectivoUbicacion.getColectivoSocialId())
                .ubicacionId(colectivoUbicacion.getUbicacionId())
                .estado(colectivoUbicacion.getEstado())
                .build();
    }

    private ColectivoUbicacion convertToEntity(ColectivoUbicacionDTO dto) {
        return ColectivoUbicacion.builder()
                .id(dto.getId())
                .colectivoSocialId(dto.getColectivoSocialId())
                .ubicacionId(dto.getUbicacionId())
                .estado(dto.getEstado())
                .build();
    }
}