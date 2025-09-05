package com.flm.sistema_gestion_flm.service;

import com.flm.sistema_gestion_flm.model.entity.AreaProgramatica;
import com.flm.sistema_gestion_flm.model.enums.TipoAreaProgramatica;

import java.util.List;
import java.util.Optional;

/**
 * Interfaz de servicio para la gestión de áreas programáticas
 * Define las operaciones disponibles para la gestión de áreas programáticas
 */
public interface AreaProgramaticaService {

    /**
     * Obtiene todas las áreas programáticas
     * @return Lista de todas las áreas programáticas
     */
    List<AreaProgramatica> obtenerTodas();

    /**
     * Obtiene un área programática por su ID
     * @param id ID del área programática
     * @return Optional con el área programática si existe
     */
    Optional<AreaProgramatica> obtenerPorId(Long id);

    /**
     * Obtiene áreas programáticas por tipo
     * @param tipo Tipo de área programática
     * @return Lista de áreas programáticas del tipo especificado
     */
    List<AreaProgramatica> obtenerPorTipo(TipoAreaProgramatica tipo);

    /**
     * Obtiene áreas programáticas activas
     * @return Lista de áreas programáticas activas
     */
    List<AreaProgramatica> obtenerActivas();

    /**
     * Crea una nueva área programática
     * @param areaProgramatica Área programática a crear
     * @return Área programática creada
     */
    AreaProgramatica crear(AreaProgramatica areaProgramatica);

    /**
     * Actualiza un área programática existente
     * @param id ID del área programática a actualizar
     * @param areaProgramatica Datos actualizados del área programática
     * @return Área programática actualizada
     */
    AreaProgramatica actualizar(Long id, AreaProgramatica areaProgramatica);

    /**
     * Elimina un área programática
     * @param id ID del área programática a eliminar
     */
    void eliminar(Long id);

    /**
     * Verifica si existe un área programática con el nombre especificado
     * @param nombre Nombre a verificar
     * @return true si existe un área programática con ese nombre
     */
    boolean existePorNombre(String nombre);

    /**
     * Obtiene estadísticas de áreas programáticas
     * @return Objeto con estadísticas de áreas programáticas
     */
    Object obtenerEstadisticas();

    /**
     * Activa o desactiva un área programática
     * @param id ID del área programática
     * @param activo Estado de activación
     * @return Área programática actualizada
     */
    AreaProgramatica cambiarEstado(Long id, Boolean activo);
}