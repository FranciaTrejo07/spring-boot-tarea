package com.flm.sistema_gestion_flm.repository;

import com.flm.sistema_gestion_flm.model.entity.AreaProgramatica;
import com.flm.sistema_gestion_flm.model.enums.TipoAreaProgramatica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la gestión de áreas programáticas
 * Proporciona métodos para operaciones CRUD y consultas personalizadas
 */
@Repository
public interface AreaProgramaticaRepository extends JpaRepository<AreaProgramatica, Long> {

    /**
     * Busca un área programática por su nombre exacto
     * @param nombre Nombre del área programática
     * @return Optional con el área programática si existe
     */
    Optional<AreaProgramatica> findByNombre(String nombre);

    /**
     * Busca áreas programáticas que contengan en su nombre el texto proporcionado (insensible a mayúsculas/minúsculas)
     * @param nombre Texto a buscar en el nombre
     * @return Lista de áreas programáticas que coinciden con el criterio
     */
    List<AreaProgramatica> findByNombreContainingIgnoreCase(String nombre);

    /**
     * Busca áreas programáticas por tipo
     * @param tipo Tipo de área programática
     * @return Lista de áreas programáticas del tipo especificado
     */
    List<AreaProgramatica> findByTipo(TipoAreaProgramatica tipo);

    /**
     * Busca áreas programáticas activas
     * @param activo Estado de activación
     * @return Lista de áreas programáticas según su estado de activación
     */
    List<AreaProgramatica> findByActivo(Boolean activo);

    /**
     * Cuenta el número total de áreas programáticas activas
     * @return Número de áreas programáticas activas
     */
    Long countByActivoTrue();

    /**
     * Busca áreas programáticas por tipo y estado de activación
     * @param tipo Tipo de área programática
     * @param activo Estado de activación
     * @return Lista de áreas programáticas que coinciden con ambos criterios
     */
    List<AreaProgramatica> findByTipoAndActivo(TipoAreaProgramatica tipo, Boolean activo);

    /**
     * Consulta personalizada para obtener áreas programáticas con sus proyectos relacionados
     * @return Lista de áreas programáticas con información de proyectos
     */
    @Query("SELECT a FROM AreaProgramatica a LEFT JOIN FETCH a.proyectos WHERE a.activo = true")
    List<AreaProgramatica> findAllWithProyectos();

    /**
     * Consulta personalizada para contar proyectos por área programática
     * @param areaId ID del área programática
     * @return Número de proyectos asociados al área programática
     */
    @Query("SELECT COUNT(p) FROM Proyecto p WHERE p.areaProgramatica.id = :areaId")
    Long countProyectosByAreaId(@Param("areaId") Long areaId);

    /**
     * Consulta personalizada para verificar si existe un área programática con el mismo nombre, excluyendo un ID específico
     * @param nombre Nombre a verificar
     * @param id ID a excluir (para operaciones de actualización)
     * @return Verdadero si existe otra área programática con el mismo nombre
     */
    @Query("SELECT CASE WHEN COUNT(a) > 0 THEN true ELSE false END FROM AreaProgramatica a WHERE a.nombre = :nombre AND a.id <> :id")
    Boolean existsByNombreExcludingId(@Param("nombre") String nombre, @Param("id") Long id);
}