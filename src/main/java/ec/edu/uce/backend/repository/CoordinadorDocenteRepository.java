package ec.edu.uce.backend.repository;

import ec.edu.uce.backend.entity.Carrera;
import ec.edu.uce.backend.entity.CoordinadorDocente;
import ec.edu.uce.backend.entity.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CoordinadorDocenteRepository extends JpaRepository<CoordinadorDocente, Long> {
    List<CoordinadorDocente> findByPersonaId(Long personaId);
    List<CoordinadorDocente> findByCarreraId(Long carreraId);
    Optional<CoordinadorDocente> findByPersonaAndCarrera(Persona persona, Carrera carrera);
}