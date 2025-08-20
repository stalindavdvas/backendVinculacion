package ec.edu.uce.backend.repository;
import ec.edu.uce.backend.entity.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PersonaRepository extends JpaRepository<Persona, Long> {
    Optional<Persona> findByIdentificacion(String identificacion);
    Optional<Persona> findByMailPersonal(String mailPersonal);
    Optional<Persona> findByMailInstitucional(String mailInstitucional);
}
