package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.AdministradorColectivoDTO;
import java.util.List;

public interface AdministradorColectivoService {
    List<AdministradorColectivoDTO> getAllAdministradores();
    AdministradorColectivoDTO getAdministradorById(Long id);
    List<AdministradorColectivoDTO> getAdministradoresByColectivoSocialId(Long colectivoSocialId);
    List<AdministradorColectivoDTO> getAdministradoresByCreatedBy(Long createdBy);
    List<AdministradorColectivoDTO> getAdministradoresByPersonaId(Long personaId);
    AdministradorColectivoDTO createAdministrador(AdministradorColectivoDTO administradorDTO);
    AdministradorColectivoDTO updateAdministrador(Long id, AdministradorColectivoDTO administradorDTO);
    void deleteAdministrador(Long id);
}