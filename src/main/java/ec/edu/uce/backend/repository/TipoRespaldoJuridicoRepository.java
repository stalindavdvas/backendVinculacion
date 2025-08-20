package ec.edu.uce.backend.repository;

import ec.edu.uce.backend.entity.TipoRespaldoJuridico;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface TipoRespaldoJuridicoRepository extends JpaRepository<TipoRespaldoJuridico, Long> {
    Optional<TipoRespaldoJuridico> findByDescripcion(String descripcion);
}