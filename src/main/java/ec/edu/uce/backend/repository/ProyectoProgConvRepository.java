package ec.edu.uce.backend.repository;

import ec.edu.uce.backend.entity.ProyectoProgConv;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProyectoProgConvRepository extends JpaRepository<ProyectoProgConv, Long> {
    List<ProyectoProgConv> findByProyectoId(Long proyectoId);
    List<ProyectoProgConv> findByProgramaId(Long programaId);
    List<ProyectoProgConv> findByConvenioId(Long convenioId);
    List<ProyectoProgConv> findByCreatedBy(Long createdBy);
    List<ProyectoProgConv> findByEstadoProceso(Integer estadoProceso);
    List<ProyectoProgConv> findByCarreraId(Long carreraId);
    List<ProyectoProgConv> findByPeriodoAcademicoId(Long periodoAcademicoId);
}