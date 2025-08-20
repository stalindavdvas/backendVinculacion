package ec.edu.uce.backend.security.services;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Objects;

public class UserDetailsImpl implements UserDetails {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String username; // Este será el nick
    private String identificacion;
    private String primerApellido;
    private String segundoApellido;
    private String nombres;
    private String mailPersonal;
    private String mailInstitucional;
    @JsonIgnore
    private String password;
    private Collection<? extends GrantedAuthority> authorities;

    public UserDetailsImpl(Long id, String username, String identificacion,
                           String primerApellido, String segundoApellido, String nombres,
                           String mailPersonal, String mailInstitucional, String password,
                           Collection<? extends GrantedAuthority> authorities) {
        this.id = id;
        this.username = username;
        this.identificacion = identificacion;
        this.primerApellido = primerApellido;
        this.segundoApellido = segundoApellido;
        this.nombres = nombres;
        this.mailPersonal = mailPersonal;
        this.mailInstitucional = mailInstitucional;
        this.password = password;
        this.authorities = authorities;
    }

    public static UserDetailsImpl build(ec.edu.uce.backend.entity.Usuario usuario,
                                        ec.edu.uce.backend.entity.Persona persona,
                                        List<GrantedAuthority> authorities) {
        return new UserDetailsImpl(
                usuario.getId(),
                usuario.getNick(),
                persona.getIdentificacion(),
                persona.getPrimerApellido(),
                persona.getSegundoApellido(),
                persona.getNombres(),
                persona.getMailPersonal(),
                persona.getMailInstitucional(),
                usuario.getPassword(),
                authorities);
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    public Long getId() {
        return id;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public String getPrimerApellido() {
        return primerApellido;
    }

    public String getSegundoApellido() {
        return segundoApellido;
    }

    public String getNombres() {
        return nombres;
    }

    public String getMailPersonal() {
        return mailPersonal;
    }

    public String getMailInstitucional() {
        return mailInstitucional;
    }

    public String getFullName() {
        return nombres + " " + primerApellido +
                (segundoApellido != null ? " " + segundoApellido : "");
    }

    public String getEmail() {
        return mailInstitucional != null ? mailInstitucional : mailPersonal;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        UserDetailsImpl user = (UserDetailsImpl) o;
        return Objects.equals(id, user.id);
    }
}