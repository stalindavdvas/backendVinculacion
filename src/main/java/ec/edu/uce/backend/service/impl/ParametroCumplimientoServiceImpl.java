package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.ParametroCumplimientoDTO;
import ec.edu.uce.backend.entity.ParametroCumplimiento;
import ec.edu.uce.backend.repository.ParametroCumplimientoRepository;
import ec.edu.uce.backend.service.ParametroCumplimientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ParametroCumplimientoServiceImpl implements ParametroCumplimientoService {

    @Autowired
    private ParametroCumplimientoRepository parametroCumplimientoRepository;

    @Override
    public List<ParametroCumplimientoDTO> getAllParametros() {
        return parametroCumplimientoRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ParametroCumplimientoDTO getParametroById(Long id) {
        return parametroCumplimientoRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public List<ParametroCumplimientoDTO> getParametrosByDescripcion(String descripcion) {
        return parametroCumplimientoRepository.findByDescripcionContaining(descripcion).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ParametroCumplimientoDTO getParametroByDescripcion(String descripcion) {
        return parametroCumplimientoRepository.findByDescripcion(descripcion)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public ParametroCumplimientoDTO createParametro(ParametroCumplimientoDTO parametroDTO) {
        ParametroCumplimiento parametro = convertToEntity(parametroDTO);
        ParametroCumplimiento saved = parametroCumplimientoRepository.save(parametro);
        return convertToDto(saved);
    }

    @Override
    public ParametroCumplimientoDTO updateParametro(Long id, ParametroCumplimientoDTO parametroDTO) {
        ParametroCumplimiento parametro = parametroCumplimientoRepository.findById(id).orElse(null);
        if (parametro != null) {
            parametro.setDescripcion(parametroDTO.getDescripcion());

            ParametroCumplimiento updated = parametroCumplimientoRepository.save(parametro);
            return convertToDto(updated);
        }
        return null;
    }

    @Override
    public void deleteParametro(Long id) {
        parametroCumplimientoRepository.deleteById(id);
    }

    private ParametroCumplimientoDTO convertToDto(ParametroCumplimiento parametro) {
        return ParametroCumplimientoDTO.builder()
                .id(parametro.getId())
                .descripcion(parametro.getDescripcion())
                .build();
    }

    private ParametroCumplimiento convertToEntity(ParametroCumplimientoDTO dto) {
        return ParametroCumplimiento.builder()
                .id(dto.getId())
                .descripcion(dto.getDescripcion())
                .build();
    }
}