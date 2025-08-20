package ec.edu.uce.backend.repository;

import ec.edu.uce.backend.entity.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {
    List<Proyecto> findByCreatedBy(Long createdBy);
    List<Proyecto> findByEstado(Integer estado);
    List<Proyecto> findByTipoDisciplina(Integer tipoDisciplina);
    List<Proyecto> findByCodigoContaining(String codigo);
}