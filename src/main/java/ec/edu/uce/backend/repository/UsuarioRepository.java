package ec.edu.uce.backend.repository;

import ec.edu.uce.backend.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByNick(String nick);
    Optional<Usuario> findByIdentificacion(String identificacion);
    Optional<Usuario> findByPersonaId(Long personaId);
}