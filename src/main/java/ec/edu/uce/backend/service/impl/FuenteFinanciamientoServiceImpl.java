package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.FuenteFinanciamientoDTO;
import ec.edu.uce.backend.entity.FuenteFinanciamiento;
import ec.edu.uce.backend.repository.FuenteFinanciamientoRepository;
import ec.edu.uce.backend.service.FuenteFinanciamientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FuenteFinanciamientoServiceImpl implements FuenteFinanciamientoService {

    @Autowired
    private FuenteFinanciamientoRepository fuenteFinanciamientoRepository;

    @Override
    public List<FuenteFinanciamientoDTO> getAllFuentes() {
        return fuenteFinanciamientoRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public FuenteFinanciamientoDTO getFuenteById(Long id) {
        return fuenteFinanciamientoRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public List<FuenteFinanciamientoDTO> getFuentesByDescripcion(String descripcion) {
        return fuenteFinanciamientoRepository.findByDescripcionContaining(descripcion).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public FuenteFinanciamientoDTO getFuenteByDescripcion(String descripcion) {
        return fuenteFinanciamientoRepository.findByDescripcion(descripcion)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public FuenteFinanciamientoDTO createFuente(FuenteFinanciamientoDTO fuenteDTO) {
        FuenteFinanciamiento fuente = convertToEntity(fuenteDTO);
        FuenteFinanciamiento saved = fuenteFinanciamientoRepository.save(fuente);
        return convertToDto(saved);
    }

    @Override
    public FuenteFinanciamientoDTO updateFuente(Long id, FuenteFinanciamientoDTO fuenteDTO) {
        FuenteFinanciamiento fuente = fuenteFinanciamientoRepository.findById(id).orElse(null);
        if (fuente != null) {
            fuente.setDescripcion(fuenteDTO.getDescripcion());

            FuenteFinanciamiento updated = fuenteFinanciamientoRepository.save(fuente);
            return convertToDto(updated);
        }
        return null;
    }

    @Override
    public void deleteFuente(Long id) {
        fuenteFinanciamientoRepository.deleteById(id);
    }

    private FuenteFinanciamientoDTO convertToDto(FuenteFinanciamiento fuente) {
        return FuenteFinanciamientoDTO.builder()
                .id(fuente.getId())
                .descripcion(fuente.getDescripcion())
                .build();
    }

    private FuenteFinanciamiento convertToEntity(FuenteFinanciamientoDTO dto) {
        return FuenteFinanciamiento.builder()
                .id(dto.getId())
                .descripcion(dto.getDescripcion())
                .build();
    }
}