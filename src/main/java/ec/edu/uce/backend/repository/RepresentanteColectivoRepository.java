package ec.edu.uce.backend.repository;

import ec.edu.uce.backend.entity.RepresentanteColectivo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RepresentanteColectivoRepository extends JpaRepository<RepresentanteColectivo, Long> {
    List<RepresentanteColectivo> findByColectivoSocialId(Long colectivoSocialId);
    List<RepresentanteColectivo> findByCreatedBy(Long createdBy);
    List<RepresentanteColectivo> findByPersonaId(Long personaId);
    List<RepresentanteColectivo> findByEstado(Integer estado);
}