package ec.edu.uce.backend.service.impl;

import ec.edu.uce.backend.dto.JwtResponseDTO;
import ec.edu.uce.backend.dto.LoginRequestDTO;
import ec.edu.uce.backend.entity.Usuario;
import ec.edu.uce.backend.entity.UsuarioRol;
import ec.edu.uce.backend.repository.UsuarioRepository;
import ec.edu.uce.backend.repository.UsuarioRolRepository;
import ec.edu.uce.backend.security.jwt.JwtUtils;
import ec.edu.uce.backend.security.services.UserDetailsImpl;
import ec.edu.uce.backend.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    UsuarioRepository usuarioRepository;

    @Autowired
    UsuarioRolRepository usuarioRolRepository;

    @Autowired
    JwtUtils jwtUtils;

    @Override
    public JwtResponseDTO authenticateUser(LoginRequestDTO loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getNick(), loginRequest.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken(authentication);

        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        List<String> roles = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .map(role -> role.replace("ROLE_", ""))
                .collect(Collectors.toList());

        return JwtResponseDTO.builder()
                .id(userDetails.getId())
                .token(jwt)
                .loginTime(LocalDateTime.now())
                .fullName(userDetails.getFullName())
                .email(userDetails.getEmail())
                .roles(roles)
                .username(userDetails.getUsername())
                .build();
    }

    @Override
    public boolean validateToken(String token) {
        return jwtUtils.validateJwtToken(token);
    }
}