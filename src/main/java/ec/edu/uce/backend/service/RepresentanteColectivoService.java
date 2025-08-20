package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.RepresentanteColectivoDTO;
import java.util.List;

public interface RepresentanteColectivoService {
    List<RepresentanteColectivoDTO> getAllRepresentantes();
    RepresentanteColectivoDTO getRepresentanteById(Long id);
    List<RepresentanteColectivoDTO> getRepresentantesByColectivoSocialId(Long colectivoSocialId);
    List<RepresentanteColectivoDTO> getRepresentantesByCreatedBy(Long createdBy);
    List<RepresentanteColectivoDTO> getRepresentantesByPersonaId(Long personaId);
    List<RepresentanteColectivoDTO> getRepresentantesByEstado(Integer estado);
    RepresentanteColectivoDTO createRepresentante(RepresentanteColectivoDTO representanteDTO);
    RepresentanteColectivoDTO updateRepresentante(Long id, RepresentanteColectivoDTO representanteDTO);
    void deleteRepresentante(Long id);
}