package ec.edu.uce.backend.repository;

import ec.edu.uce.backend.entity.Persona;
import ec.edu.uce.backend.entity.RepresentanteConvenio;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface RepresentanteConvenioRepository extends JpaRepository<RepresentanteConvenio, Long> {
    List<RepresentanteConvenio> findByPersonaId(Long personaId);
    Optional<RepresentanteConvenio> findByPersona(Persona persona);
}