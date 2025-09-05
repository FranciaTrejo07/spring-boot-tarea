package com.flm.sistema_gestion_flm.service;

import com.flm.sistema_gestion_flm.model.entity.Pais;

import java.util.List;
import java.util.Optional;

/**
 * Interfaz de servicio para la gestión de países
 * Define las operaciones disponibles para la gestión de países
 */
public interface PaisService {

    /**
     * Obtiene todos los países
     * @return Lista de todos los países
     */
    List<Pais> obtenerTodos();

    /**
     * Obtiene un país por su ID
     * @param id ID del país
     * @return Optional con el país si existe
     */
    Optional<Pais> obtenerPorId(Long id);

    /**
     * Obtiene países activos
     * @return Lista de países activos
     */
    List<Pais> obtenerActivos();

    /**
     * Crea un nuevo país
     * @param pais País a crear
     * @return País creado
     */
    Pais crear(Pais pais);

    /**
     * Actualiza un país existente
     * @param id ID del país a actualizar
     * @param pais Datos actualizados del país
     * @return País actualizado
     */
    Pais actualizar(Long id, Pais pais);

    /**
     * Elimina un país
     * @param id ID del país a eliminar
     */
    void eliminar(Long id);

    /**
     * Verifica si existe un país con el nombre especificado
     * @param nombre Nombre a verificar
     * @return true si existe un país con ese nombre
     */
    boolean existePorNombre(String nombre);

    /**
     * Verifica si existe un país con el código especificado
     * @param codigo Código a verificar
     * @return true si existe un país con ese código
     */
    boolean existePorCodigo(String codigo);

    /**
     * Obtiene estadísticas de países
     * @return Objeto con estadísticas de países
     */
    Object obtenerEstadisticas();

    /**
     * Activa o desactiva un país
     * @param id ID del país
     * @param activo Estado de activación
     * @return País actualizada
     */
    Pais cambiarEstado(Long id, Boolean activo);
}