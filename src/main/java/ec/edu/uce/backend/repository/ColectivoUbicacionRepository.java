package ec.edu.uce.backend.repository;

import ec.edu.uce.backend.entity.ColectivoUbicacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ColectivoUbicacionRepository extends JpaRepository<ColectivoUbicacion, Long> {
    List<ColectivoUbicacion> findByColectivoSocialId(Long colectivoSocialId);
    List<ColectivoUbicacion> findByUbicacionId(Long ubicacionId);
    List<ColectivoUbicacion> findByEstado(Integer estado);
}