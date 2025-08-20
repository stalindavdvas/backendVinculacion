package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.ConvenioDTO;
import java.util.List;

public interface ConvenioService {
    List<ConvenioDTO> getAllConvenios();
    ConvenioDTO getConvenioById(Long id);
    List<ConvenioDTO> getConveniosByCreatedBy(Long createdBy);
    List<ConvenioDTO> getConveniosByEstado(Integer estado);
    List<ConvenioDTO> getConveniosByTipo(Integer tipo);
    ConvenioDTO createConvenio(ConvenioDTO convenioDTO);
    ConvenioDTO updateConvenio(Long id, ConvenioDTO convenioDTO);
    void deleteConvenio(Long id);
}