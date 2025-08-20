package ec.edu.uce.backend.security.services;

import ec.edu.uce.backend.entity.Usuario;
import ec.edu.uce.backend.entity.Persona;
import ec.edu.uce.backend.entity.UsuarioRol;
import ec.edu.uce.backend.entity.Rol;
import ec.edu.uce.backend.repository.UsuarioRepository;
import ec.edu.uce.backend.repository.PersonaRepository;
import ec.edu.uce.backend.repository.UsuarioRolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    UsuarioRepository usuarioRepository;

    @Autowired
    PersonaRepository personaRepository;

    @Autowired
    UsuarioRolRepository usuarioRolRepository;

    @Override
    @Transactional
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByNick(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado con nick: " + username));

        Persona persona = personaRepository.findById(usuario.getPersona().getId())
                .orElseThrow(() -> new UsernameNotFoundException("Persona no encontrada para el usuario: " + username));

        List<UsuarioRol> usuarioRoles = usuarioRolRepository.findByUsuario(usuario);
        List<GrantedAuthority> authorities = usuarioRoles.stream()
                .map(usuarioRol -> new SimpleGrantedAuthority("ROLE_" + usuarioRol.getRol().getDescripcion().toUpperCase()))
                .collect(Collectors.toList());

        return UserDetailsImpl.build(usuario, persona, authorities);
    }
}