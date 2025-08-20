package ec.edu.uce.backend.repository;

import ec.edu.uce.backend.entity.Dependencia;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface DependenciaRepository extends JpaRepository<Dependencia, Long> {
    List<Dependencia> findByDescripcionContaining(String descripcion);
    Optional<Dependencia> findByDescripcion(String descripcion);
}