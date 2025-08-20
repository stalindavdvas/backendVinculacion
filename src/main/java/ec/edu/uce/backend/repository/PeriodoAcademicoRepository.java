package ec.edu.uce.backend.repository;

import ec.edu.uce.backend.entity.PeriodoAcademico;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PeriodoAcademicoRepository extends JpaRepository<PeriodoAcademico, Long> {
    List<PeriodoAcademico> findByEstado(Integer estado);
    List<PeriodoAcademico> findByDescripcionContaining(String descripcion);
}