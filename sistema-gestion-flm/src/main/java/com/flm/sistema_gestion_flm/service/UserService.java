package com.flm.sistema_gestion_flm.service;

import com.flm.sistema_gestion_flm.model.entity.User;
import com.flm.sistema_gestion_flm.model.enums.RolUsuario;

import java.util.List;
import java.util.Optional;

/**
 * Interfaz de servicio para la gestión de usuarios
 * Define las operaciones disponibles para la gestión de usuarios
 */
public interface UserService {

    /**
     * Obtiene todos los usuarios
     * @return Lista de todos los usuarios
     */
    List<User> obtenerTodos();

    /**
     * Obtiene un usuario por su ID
     * @param id ID del usuario
     * @return Optional con el usuario si existe
     */
    Optional<User> obtenerPorId(Long id);

    /**
     * Obtiene un usuario por su nombre de usuario
     * @param username Nombre de usuario
     * @return Optional con el usuario si existe
     */
    Optional<User> obtenerPorUsername(String username);

    /**
     * Obtiene un usuario por su correo electrónico
     * @param email Correo electrónico
     * @return Optional con el usuario si existe
     */
    Optional<User> obtenerPorEmail(String email);

    /**
     * Obtiene usuarios por rol
     * @param rol Rol del usuario
     * @return Lista de usuarios con el rol especificado
     */
    List<User> obtenerPorRol(RolUsuario rol);

    /**
     * Obtiene usuarios por país asignado
     * @param paisAsignado País asignado
     * @return Lista de usuarios asignados al país especificado
     */
    List<User> obtenerPorPaisAsignado(String paisAsignado);

    /**
     * Obtiene usuarios activos
     * @return Lista de usuarios activos
     */
    List<User> obtenerActivos();

    /**
     * Crea un nuevo usuario
     * @param user Usuario a crear
     * @return Usuario creado
     */
    User crear(User user);

    /**
     * Actualiza un usuario existente
     * @param id ID del usuario a actualizar
     * @param user Datos actualizados del usuario
     * @return Usuario actualizado
     */
    User actualizar(Long id, User user);

    /**
     * Elimina un usuario
     * @param id ID del usuario a eliminar
     */
    void eliminar(Long id);

    /**
     * Verifica si existe un usuario con el nombre de usuario especificado
     * @param username Nombre de usuario a verificar
     * @return true si existe un usuario con ese nombre de usuario
     */
    boolean existePorUsername(String username);

    /**
     * Verifica si existe un usuario con el correo electrónico especificado
     * @param email Correo electrónico a verificar
     * @return true si existe un usuario con ese correo electrónico
     */
    boolean existePorEmail(String email);

    /**
     * Obtiene estadísticas de usuarios
     * @return Objeto con estadísticas de usuarios
     */
    Object obtenerEstadisticas();

    /**
     * Activa o desactiva un usuario
     * @param id ID del usuario
     * @param activo Estado de activación
     * @return Usuario actualizado
     */
    User cambiarEstado(Long id, Boolean activo);

    /**
     * Cambia la contraseña de un usuario
     * @param id ID del usuario
     * @param nuevaPassword Nueva contraseña
     * @return Usuario actualizado
     */
    User cambiarPassword(Long id, String nuevaPassword);

    /**
     * Asigna roles a un usuario
     * @param id ID del usuario
     * @param roles Lista de roles a asignar
     * @return Usuario actualizado
     */
    User asignarRoles(Long id, List<RolUsuario> roles);
}