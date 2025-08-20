package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.UbicacionDTO;
import ec.edu.uce.backend.entity.Ubicacion;
import ec.edu.uce.backend.repository.UbicacionRepository;
import ec.edu.uce.backend.service.UbicacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UbicacionServiceImpl implements UbicacionService {

    @Autowired
    private UbicacionRepository ubicacionRepository;

    @Override
    public List<UbicacionDTO> getAllUbicaciones() {
        return ubicacionRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public UbicacionDTO getUbicacionById(Long id) {
        return ubicacionRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public List<UbicacionDTO> getUbicacionesByPadreId(Long padreId) {
        return ubicacionRepository.findByPadreId(padreId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public UbicacionDTO createUbicacion(UbicacionDTO ubicacionDTO) {
        Ubicacion ubicacion = convertToEntity(ubicacionDTO);
        Ubicacion saved = ubicacionRepository.save(ubicacion);
        return convertToDto(saved);
    }

    @Override
    public UbicacionDTO updateUbicacion(Long id, UbicacionDTO ubicacionDTO) {
        Ubicacion ubicacion = ubicacionRepository.findById(id).orElse(null);
        if (ubicacion != null) {
            ubicacion.setPadreId(ubicacionDTO.getPadreId());
            Ubicacion updated = ubicacionRepository.save(ubicacion);
            return convertToDto(updated);
        }
        return null;
    }

    @Override
    public void deleteUbicacion(Long id) {
        ubicacionRepository.deleteById(id);
    }

    private UbicacionDTO convertToDto(Ubicacion ubicacion) {
        return UbicacionDTO.builder()
                .id(ubicacion.getId())
                .padreId(ubicacion.getPadreId())
                .build();
    }

    private Ubicacion convertToEntity(UbicacionDTO dto) {
        return Ubicacion.builder()
                .id(dto.getId())
                .padreId(dto.getPadreId())
                .build();
    }
}