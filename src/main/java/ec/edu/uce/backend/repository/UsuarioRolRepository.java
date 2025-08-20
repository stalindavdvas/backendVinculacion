package ec.edu.uce.backend.repository;

import ec.edu.uce.backend.entity.Rol;
import ec.edu.uce.backend.entity.Usuario;
import ec.edu.uce.backend.entity.UsuarioRol;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UsuarioRolRepository extends JpaRepository<UsuarioRol, Long> {
    List<UsuarioRol> findByUsuarioId(Long usuarioId);
    List<UsuarioRol> findByRolId(Long rolId);
    Optional<UsuarioRol> findByUsuarioAndRol(Usuario usuario, Rol rol);
    List<UsuarioRol> findByUsuario(Usuario usuario);
    List<UsuarioRol> findByRol(Rol rol);
}