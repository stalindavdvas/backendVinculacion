package ec.edu.uce.backend.repository;

import ec.edu.uce.backend.entity.AdministradorConvenio;
import ec.edu.uce.backend.entity.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface AdministradorConvenioRepository extends JpaRepository<AdministradorConvenio, Long> {
    List<AdministradorConvenio> findByPersonaId(Long personaId);
    Optional<AdministradorConvenio> findByPersona(Persona persona);
}