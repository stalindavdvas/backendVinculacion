package ec.edu.uce.backend.repository;

import ec.edu.uce.backend.entity.Programa;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProgramaRepository extends JpaRepository<Programa, Long> {
    List<Programa> findByCreatedBy(Long createdBy);
    List<Programa> findByEstado(Integer estado);
    List<Programa> findByNombreContaining(String nombre);
    List<Programa> findByCoordinadorDocenteId(Long coordinadorDocenteId);
}