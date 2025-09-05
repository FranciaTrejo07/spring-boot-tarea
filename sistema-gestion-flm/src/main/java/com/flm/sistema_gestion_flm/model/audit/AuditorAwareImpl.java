package com.flm.sistema_gestion_flm.model.audit;

import com.flm.sistema_gestion_flm.model.entity.User;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Implementación de AuditorAware para capturar automáticamente
 * el usuario actual en operaciones de auditoría de JPA
 */
@Component
public class AuditorAwareImpl implements AuditorAware<String> {

    @Override
    public Optional<String> getCurrentAuditor() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            return Optional.of("system");
        }

        Object principal = authentication.getPrincipal();
        if (principal instanceof User) {
            return Optional.of(((User) principal).getUsername());
        } else if (principal instanceof String) {
            return Optional.of((String) principal);
        } else {
            return Optional.of("anonymous");
        }
    }
}