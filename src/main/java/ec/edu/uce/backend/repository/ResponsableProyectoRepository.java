package ec.edu.uce.backend.repository;

import ec.edu.uce.backend.entity.Persona;
import ec.edu.uce.backend.entity.ResponsableProyecto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ResponsableProyectoRepository extends JpaRepository<ResponsableProyecto, Long> {
    List<ResponsableProyecto> findByPersonaId(Long personaId);
    Optional<ResponsableProyecto> findByPersona(Persona persona);
}