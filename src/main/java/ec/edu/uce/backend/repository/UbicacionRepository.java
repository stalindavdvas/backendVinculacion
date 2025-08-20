package ec.edu.uce.backend.repository;

import ec.edu.uce.backend.entity.Ubicacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UbicacionRepository extends JpaRepository<Ubicacion, Long> {
    List<Ubicacion> findByPadreId(Long padreId);
}