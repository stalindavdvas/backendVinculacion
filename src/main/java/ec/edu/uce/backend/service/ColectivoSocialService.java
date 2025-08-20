package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.ColectivoSocialDTO;
import java.util.List;

public interface ColectivoSocialService {
    List<ColectivoSocialDTO> getAllColectivos();
    ColectivoSocialDTO getColectivoById(Long id);
    List<ColectivoSocialDTO> getColectivosByCreatedBy(Long createdBy);
    List<ColectivoSocialDTO> getColectivosByTipo(Integer tipo);
    ColectivoSocialDTO createColectivo(ColectivoSocialDTO colectivoDTO);
    ColectivoSocialDTO updateColectivo(Long id, ColectivoSocialDTO colectivoDTO);
    void deleteColectivo(Long id);
}