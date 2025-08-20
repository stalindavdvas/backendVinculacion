package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.ResponsableProyectoDTO;
import java.util.List;

public interface ResponsableProyectoService {
    List<ResponsableProyectoDTO> getAllResponsables();
    ResponsableProyectoDTO getResponsableById(Long id);
    List<ResponsableProyectoDTO> getResponsablesByPersonaId(Long personaId);
    ResponsableProyectoDTO createResponsable(ResponsableProyectoDTO responsableDTO);
    ResponsableProyectoDTO updateResponsable(Long id, ResponsableProyectoDTO responsableDTO);
    void deleteResponsable(Long id);
}