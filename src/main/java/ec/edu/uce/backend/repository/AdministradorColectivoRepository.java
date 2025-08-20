package ec.edu.uce.backend.repository;

import ec.edu.uce.backend.entity.AdministradorColectivo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AdministradorColectivoRepository extends JpaRepository<AdministradorColectivo, Long> {
    List<AdministradorColectivo> findByColectivoSocialId(Long colectivoSocialId);
    List<AdministradorColectivo> findByCreatedBy(Long createdBy);
    List<AdministradorColectivo> findByPersonaId(Long personaId);
}