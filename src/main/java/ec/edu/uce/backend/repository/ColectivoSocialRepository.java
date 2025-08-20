package ec.edu.uce.backend.repository;

import ec.edu.uce.backend.entity.ColectivoSocial;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ColectivoSocialRepository extends JpaRepository<ColectivoSocial, Long> {
    List<ColectivoSocial> findByCreatedBy(Long createdBy);
    List<ColectivoSocial> findByTipo(Integer tipo);
}