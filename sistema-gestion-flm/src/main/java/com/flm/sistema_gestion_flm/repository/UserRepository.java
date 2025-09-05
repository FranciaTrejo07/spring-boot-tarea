package com.flm.sistema_gestion_flm.repository;

import com.flm.sistema_gestion_flm.model.entity.User;
import com.flm.sistema_gestion_flm.model.enums.RolUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la gestión de usuarios
 * Proporciona métodos para operaciones CRUD y consultas personalizadas
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Busca un usuario por nombre de usuario
     * @param username Nombre de usuario
     * @return Optional con el usuario si existe
     */
    Optional<User> findByUsername(String username);

    /**
     * Busca un usuario por correo electrónico
     * @param email Correo electrónico
     * @return Optional con el usuario si existe
     */
    Optional<User> findByEmail(String email);

    /**
     * Verifica si existe un usuario con el nombre de usuario especificado
     * @param username Nombre de usuario
     * @return Verdadero si existe un usuario con ese nombre de usuario
     */
    Boolean existsByUsername(String username);

    /**
     * Verifica si existe un usuario con el correo electrónico especificado
     * @param email Correo electrónico
     * @return Verdadero si existe un usuario con ese correo electrónico
     */
    Boolean existsByEmail(String email);

    /**
     * Busca usuarios por rol
     * @param rol Rol del usuario
     * @return Lista de usuarios con el rol especificado
     */
    @Query("SELECT u FROM User u JOIN u.roles r WHERE r = :rol")
    List<User> findByRol(@Param("rol") RolUsuario rol);

    /**
     * Busca usuarios por país asignado
     * @param paisAsignado País asignado
     * @return Lista de usuarios asignados al país especificado
     */
    List<User> findByPaisAsignado(String paisAsignado);

    /**
     * Busca usuarios activos
     * @param activo Estado de activación
     * @return Lista de usuarios según su estado de activación
     */
    List<User> findByActivo(Boolean activo);

    /**
     * Busca usuarios que contengan en su nombre o apellido el texto proporcionado (insensible a mayúsculas/minúsculas)
     * @param nombre Texto a buscar en nombre o apellido
     * @return Lista de usuarios que coinciden con el criterio
     */
    List<User> findByNombreContainingIgnoreCaseOrApellidoContainingIgnoreCase(String nombre, String apellido);

    /**
     * Cuenta el número total de usuarios activos
     * @return Número de usuarios activos
     */
    Long countByActivoTrue();

    /**
     * Consulta personalizada para verificar si existe un usuario con el mismo nombre de usuario, excluyendo un ID específico
     * @param username Nombre de usuario a verificar
     * @param id ID a excluir (para operaciones de actualización)
     * @return Verdadero si existe otro usuario con el mismo nombre de usuario
     */
    @Query("SELECT CASE WHEN COUNT(u) > 0 THEN true ELSE false END FROM User u WHERE u.username = :username AND u.id <> :id")
    Boolean existsByUsernameExcludingId(@Param("username") String username, @Param("id") Long id);

    /**
     * Consulta personalizada para verificar si existe un usuario con el mismo correo electrónico, excluyendo un ID específico
     * @param email Correo electrónico a verificar
     * @param id ID a excluir (para operaciones de actualización)
     * @return Verdadero si existe otro usuario con el mismo correo electrónico
     */
    @Query("SELECT CASE WHEN COUNT(u) > 0 THEN true ELSE false END FROM User u WHERE u.email = :email AND u.id <> :id")
    Boolean existsByEmailExcludingId(@Param("email") String email, @Param("id") Long id);

    /**
     * Consulta personalizada para obtener usuarios con un rol específico y país asignado
     * @param rol Rol del usuario
     * @param paisAsignado País asignado
     * @return Lista de usuarios que coinciden con ambos criterios
     */
    @Query("SELECT u FROM User u JOIN u.roles r WHERE r = :rol AND u.paisAsignado = :paisAsignado AND u.activo = true")
    List<User> findByRolAndPaisAsignado(@Param("rol") RolUsuario rol, @Param("paisAsignado") String paisAsignado);

    /**
     * Consulta personalizada para obtener estadísticas de usuarios por rol
     * @return Lista de objetos con conteo de usuarios por rol
     */
    @Query("SELECT r, COUNT(u) FROM User u JOIN u.roles r WHERE u.activo = true GROUP BY r")
    List<Object[]> countUsersByRol();
}