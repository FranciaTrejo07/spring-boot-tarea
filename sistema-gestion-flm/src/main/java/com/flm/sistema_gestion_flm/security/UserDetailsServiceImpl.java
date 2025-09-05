package com.flm.sistema_gestion_flm.security;

import com.flm.sistema_gestion_flm.model.entity.User;
import com.flm.sistema_gestion_flm.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Servicio para cargar detalles de usuario específicos durante la autenticación
 * Implementa la interfaz UserDetailsService de Spring Security
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    private static final Logger logger = LoggerFactory.getLogger(UserDetailsServiceImpl.class);

    private final UserRepository userRepository;

    @Autowired
    public UserDetailsServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Carga los detalles de un usuario por su nombre de usuario
     * @param username Nombre de usuario a buscar
     * @return UserDetails con la información del usuario
     * @throws UsernameNotFoundException Si el usuario no es encontrado
     */
    @Override
    @Transactional
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        logger.debug("Buscando usuario por nombre de usuario: {}", username);

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> {
                    logger.warn("Usuario no encontrado: {}", username);
                    return new UsernameNotFoundException("Usuario no encontrado: " + username);
                });

        if (!user.getActivo()) {
            logger.warn("Intento de acceso de usuario inactivo: {}", username);
            throw new UsernameNotFoundException("Usuario inactivo: " + username);
        }

        logger.debug("Usuario encontrado: {}", user.getUsername());
        return UserDetailsImpl.build(user);
    }

    /**
     * Carga los detalles de un usuario por su correo electrónico
     * @param email Correo electrónico a buscar
     * @return UserDetails con la información del usuario
     * @throws UsernameNotFoundException Si el usuario no es encontrado
     */
    @Transactional
    public UserDetails loadUserByEmail(String email) throws UsernameNotFoundException {
        logger.debug("Buscando usuario por correo electrónico: {}", email);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> {
                    logger.warn("Usuario no encontrado con email: {}", email);
                    return new UsernameNotFoundException("Usuario no encontrado con email: " + email);
                });

        if (!user.getActivo()) {
            logger.warn("Intento de acceso de usuario inactivo con email: {}", email);
            throw new UsernameNotFoundException("Usuario inactivo: " + email);
        }

        logger.debug("Usuario encontrado por email: {}", user.getEmail());
        return UserDetailsImpl.build(user);
    }

    /**
     * Verifica si un usuario existe por nombre de usuario
     * @param username Nombre de usuario a verificar
     * @return true si el usuario existe
     */
    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }

    /**
     * Verifica si un usuario existe por correo electrónico
     * @param email Correo electrónico a verificar
     * @return true si el usuario existe
     */
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    /**
     * Carga un usuario por su ID
     * @param id ID del usuario a buscar
     * @return UserDetails con la información del usuario
     * @throws UsernameNotFoundException Si el usuario no es encontrado
     */
    @Transactional
    public UserDetails loadUserById(Long id) throws UsernameNotFoundException {
        logger.debug("Buscando usuario por ID: {}", id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("Usuario no encontrado con ID: {}", id);
                    return new UsernameNotFoundException("Usuario no encontrado con ID: " + id);
                });

        if (!user.getActivo()) {
            logger.warn("Intento de acceso de usuario inactivo con ID: {}", id);
            throw new UsernameNotFoundException("Usuario inactivo con ID: " + id);
        }

        logger.debug("Usuario encontrado por ID: {}", user.getId());
        return UserDetailsImpl.build(user);
    }
}