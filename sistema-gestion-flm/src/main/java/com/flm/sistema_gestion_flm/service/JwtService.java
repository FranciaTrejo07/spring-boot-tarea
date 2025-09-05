package com.flm.sistema_gestion_flm.service;

import com.flm.sistema_gestion_flm.model.entity.User;
import io.jsonwebtoken.Claims;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Date;
import java.util.Map;
import java.util.function.Function;

/**
 * Interfaz de servicio para operaciones con JWT
 * Define las operaciones disponibles para la gestión de tokens JWT
 */
public interface JwtService {

    /**
     * Extrae el nombre de usuario desde un token JWT
     * @param token Token JWT
     * @return Nombre de usuario extraído del token
     */
    String extractUsername(String token);

    /**
     * Extrae la fecha de expiración desde un token JWT
     * @param token Token JWT
     * @return Fecha de expiración extraída del token
     */
    Date extractExpiration(String token);

    /**
     * Extrae un claim específico desde un token JWT
     * @param token Token JWT
     * @param claimsResolver Función para resolver el claim
     * @param <T> Tipo del claim
     * @return Claim extraído del token
     */
    <T> T extractClaim(String token, Function<Claims, T> claimsResolver);

    /**
     * Extrae todos los claims desde un token JWT
     * @param token Token JWT
     * @return Todos los claims del token
     */
    Claims extractAllClaims(String token);

    /**
     * Genera un token JWT para un usuario
     * @param userDetails Detalles del usuario
     * @return Token JWT generado
     */
    String generateToken(UserDetails userDetails);

    /**
     * Genera un token JWT con claims adicionales
     * @param extraClaims Claims adicionales
     * @param userDetails Detalles del usuario
     * @return Token JWT generado
     */
    String generateToken(Map<String, Object> extraClaims, UserDetails userDetails);

    /**
     * Genera un token JWT para un usuario de la entidad User
     * @param user Entidad User
     * @return Token JWT generado
     */
    String generateTokenFromUser(User user);

    /**
     * Valida un token JWT
     * @param token Token JWT a validar
     * @param userDetails Detalles del usuario
     * @return true si el token es válido
     */
    boolean isTokenValid(String token, UserDetails userDetails);

    /**
     * Verifica si un token JWT ha expirado
     * @param token Token JWT a verificar
     * @return true si el token ha expirado
     */
    boolean isTokenExpired(String token);

    /**
     * Obtiene el tiempo de expiración del token
     * @return Tiempo de expiración en milisegundos
     */
    long getExpirationTime();
}