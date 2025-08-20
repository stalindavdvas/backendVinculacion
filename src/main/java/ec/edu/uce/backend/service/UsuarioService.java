package ec.edu.uce.backend.service;

import ec.edu.uce.backend.dto.UsuarioDTO;
import java.util.List;

public interface UsuarioService {
    List<UsuarioDTO> getAllUsuarios();
    UsuarioDTO getUsuarioById(Long id);
    UsuarioDTO createUsuario(UsuarioDTO usuarioDTO);
    UsuarioDTO updateUsuario(Long id, UsuarioDTO usuarioDTO);
    void deleteUsuario(Long id);
    UsuarioDTO getUsuarioByNick(String nick);

    //metodos con personas
    List<UsuarioDTO> getAllUsuariosConPersona();
    UsuarioDTO getUsuarioByIdConPersona(Long id);
    UsuarioDTO getUsuarioByNickConPersona(String nick);
}