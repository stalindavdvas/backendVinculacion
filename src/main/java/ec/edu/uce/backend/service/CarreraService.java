package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.CarreraDTO;
import java.util.List;

public interface CarreraService {
    List<CarreraDTO> getAllCarreras();
    CarreraDTO getCarreraById(Long id);
    List<CarreraDTO> getCarrerasByDependenciaId(Long dependenciaId);
    List<CarreraDTO> getCarrerasByDescripcion(String descripcion);
    CarreraDTO createCarrera(CarreraDTO carreraDTO);
    CarreraDTO updateCarrera(Long id, CarreraDTO carreraDTO);
    void deleteCarrera(Long id);
}