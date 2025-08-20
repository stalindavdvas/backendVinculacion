package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.RepresentanteConvenioDTO;
import java.util.List;

public interface RepresentanteConvenioService {
    List<RepresentanteConvenioDTO> getAllRepresentantes();
    RepresentanteConvenioDTO getRepresentanteById(Long id);
    List<RepresentanteConvenioDTO> getRepresentantesByPersonaId(Long personaId);
    RepresentanteConvenioDTO createRepresentante(RepresentanteConvenioDTO representanteDTO);
    RepresentanteConvenioDTO updateRepresentante(Long id, RepresentanteConvenioDTO representanteDTO);
    void deleteRepresentante(Long id);
}