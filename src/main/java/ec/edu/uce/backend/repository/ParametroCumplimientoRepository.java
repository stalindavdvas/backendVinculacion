package ec.edu.uce.backend.repository;

import ec.edu.uce.backend.entity.ParametroCumplimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ParametroCumplimientoRepository extends JpaRepository<ParametroCumplimiento, Long> {
    List<ParametroCumplimiento> findByDescripcionContaining(String descripcion);
    Optional<ParametroCumplimiento> findByDescripcion(String descripcion);
}