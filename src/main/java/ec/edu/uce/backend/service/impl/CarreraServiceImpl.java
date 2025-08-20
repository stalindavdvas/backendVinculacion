package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.CarreraDTO;
import ec.edu.uce.backend.entity.Carrera;
import ec.edu.uce.backend.repository.CarreraRepository;
import ec.edu.uce.backend.service.CarreraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CarreraServiceImpl implements CarreraService {

    @Autowired
    private CarreraRepository carreraRepository;

    @Override
    public List<CarreraDTO> getAllCarreras() {
        return carreraRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public CarreraDTO getCarreraById(Long id) {
        return carreraRepository.findById(id)
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public List<CarreraDTO> getCarrerasByDependenciaId(Long dependenciaId) {
        return carreraRepository.findByDependenciaId(dependenciaId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<CarreraDTO> getCarrerasByDescripcion(String descripcion) {
        return carreraRepository.findByDescripcionContaining(descripcion).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public CarreraDTO createCarrera(CarreraDTO carreraDTO) {
        Carrera carrera = convertToEntity(carreraDTO);
        Carrera saved = carreraRepository.save(carrera);
        return convertToDto(saved);
    }

    @Override
    public CarreraDTO updateCarrera(Long id, CarreraDTO carreraDTO) {
        Carrera carrera = carreraRepository.findById(id).orElse(null);
        if (carrera != null) {
            carrera.setDescripcion(carreraDTO.getDescripcion());
            carrera.setDependenciaId(carreraDTO.getDependenciaId());

            Carrera updated = carreraRepository.save(carrera);
            return convertToDto(updated);
        }
        return null;
    }

    @Override
    public void deleteCarrera(Long id) {
        carreraRepository.deleteById(id);
    }

    private CarreraDTO convertToDto(Carrera carrera) {
        return CarreraDTO.builder()
                .id(carrera.getId())
                .descripcion(carrera.getDescripcion())
                .dependenciaId(carrera.getDependenciaId())
                .build();
    }

    private Carrera convertToEntity(CarreraDTO dto) {
        return Carrera.builder()
                .id(dto.getId())
                .descripcion(dto.getDescripcion())
                .dependenciaId(dto.getDependenciaId())
                .build();
    }
}