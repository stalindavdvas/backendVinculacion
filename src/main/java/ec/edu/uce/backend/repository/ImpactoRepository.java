package ec.edu.uce.backend.repository;

import ec.edu.uce.backend.entity.Impacto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ImpactoRepository extends JpaRepository<Impacto, Long> {
    List<Impacto> findByTipo(Integer tipo);
    List<Impacto> findByDescripcionContaining(String descripcion);
}