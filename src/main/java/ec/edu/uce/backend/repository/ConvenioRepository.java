package ec.edu.uce.backend.repository;

import ec.edu.uce.backend.entity.Convenio;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ConvenioRepository extends JpaRepository<Convenio, Long> {
    List<Convenio> findByCreatedBy(Long createdBy);
    List<Convenio> findByEstado(Integer estado);
    List<Convenio> findByTipo(Integer tipo);
}