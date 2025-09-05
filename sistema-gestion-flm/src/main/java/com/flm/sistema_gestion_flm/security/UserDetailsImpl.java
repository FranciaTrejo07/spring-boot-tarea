package com.flm.sistema_gestion_flm.security;

import com.flm.sistema_gestion_flm.model.entity.User;
import com.flm.sistema_gestion_flm.model.enums.RolUsuario;
import com.fasterxml.jackson.annotation.JsonIgnore;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Implementación de UserDetails para la autenticación y autorización con Spring Security
 * Adapta la entidad User del dominio a los requerimientos de Spring Security
 */
public class UserDetailsImpl implements UserDetails {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String username;
    private String email;

    @JsonIgnore
    private String password;

    private String nombre;
    private String apellido;
    private String paisAsignado;
    private Boolean activo;

    private Collection<? extends GrantedAuthority> authorities;

    public UserDetailsImpl(Long id, String username, String email, String password,
                           String nombre, String apellido, String paisAsignado, Boolean activo,
                           Collection<? extends GrantedAuthority> authorities) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.nombre = nombre;
        this.apellido = apellido;
        this.paisAsignado = paisAsignado;
        this.activo = activo;
        this.authorities = authorities;
    }

    /**
     * Método estático para construir un UserDetailsImpl a partir de una entidad User
     * @param user Entidad User del dominio
     * @return UserDetailsImpl configurado para Spring Security
     */
    public static UserDetailsImpl build(User user) {
        List<GrantedAuthority> authorities = user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.name()))
                .collect(Collectors.toList());

        return new UserDetailsImpl(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getPassword(),
                user.getNombre(),
                user.getApellido(),
                user.getPaisAsignado(),
                user.getActivo(),
                authorities);
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    public String getPaisAsignado() {
        return paisAsignado;
    }

    public Boolean getActivo() {
        return activo;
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
        return activo;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return activo;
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

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    /**
     * Verifica si el usuario tiene un rol específico
     * @param rol Rol a verificar
     * @return true si el usuario tiene el rol especificado
     */
    public boolean hasRole(RolUsuario rol) {
        return authorities.stream()
                .anyMatch(authority -> authority.getAuthority().equals("ROLE_" + rol.name()));
    }

    /**
     * Verifica si el usuario tiene al menos uno de los roles especificados
     * @param roles Lista de roles a verificar
     * @return true si el usuario tiene al menos uno de los roles especificados
     */
    public boolean hasAnyRole(List<RolUsuario> roles) {
        return roles.stream()
                .anyMatch(role -> hasRole(role));
    }

    @Override
    public String toString() {
        return "UserDetailsImpl{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", paisAsignado='" + paisAsignado + '\'' +
                ", activo=" + activo +
                ", authorities=" + authorities +
                '}';
    }
}