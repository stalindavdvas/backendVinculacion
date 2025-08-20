package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.AdministradorConvenioDTO;
import java.util.List;

public interface AdministradorConvenioService {
    List<AdministradorConvenioDTO> getAllAdministradores();
    AdministradorConvenioDTO getAdministradorById(Long id);
    List<AdministradorConvenioDTO> getAdministradoresByPersonaId(Long personaId);
    AdministradorConvenioDTO createAdministrador(AdministradorConvenioDTO administradorDTO);
    AdministradorConvenioDTO updateAdministrador(Long id, AdministradorConvenioDTO administradorDTO);
    void deleteAdministrador(Long id);
}