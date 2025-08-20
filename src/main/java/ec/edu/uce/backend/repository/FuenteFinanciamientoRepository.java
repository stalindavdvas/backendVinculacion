package ec.edu.uce.backend.repository;

import ec.edu.uce.backend.entity.FuenteFinanciamiento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface FuenteFinanciamientoRepository extends JpaRepository<FuenteFinanciamiento, Long> {
    List<FuenteFinanciamiento> findByDescripcionContaining(String descripcion);
    Optional<FuenteFinanciamiento> findByDescripcion(String descripcion);
}