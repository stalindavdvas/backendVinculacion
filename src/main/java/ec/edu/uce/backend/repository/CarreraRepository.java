package ec.edu.uce.backend.repository;

import ec.edu.uce.backend.entity.Carrera;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CarreraRepository extends JpaRepository<Carrera, Long> {
    List<Carrera> findByDependenciaId(Long dependenciaId);
    List<Carrera> findByDescripcionContaining(String descripcion);
}