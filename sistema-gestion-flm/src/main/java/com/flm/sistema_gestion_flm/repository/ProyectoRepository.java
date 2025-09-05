package com.flm.sistema_gestion_flm.repository;

import com.flm.sistema_gestion_flm.model.entity.Proyecto;
import com.flm.sistema_gestion_flm.model.enums.EstadoProyecto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la gestión de proyectos
 * Proporciona métodos para operaciones CRUD, consultas personalizadas y búsquedas avanzadas
 */
@Repository
public interface ProyectoRepository extends JpaRepository<Proyecto, Long>, JpaSpecificationExecutor<Proyecto> {

    /**
     * Busca proyectos por ID de país
     * @param paisId ID del país
     * @return Lista de proyectos asociados al país
     */
    List<Proyecto> findByPaisId(Long paisId);

    /**
     * Busca proyectos por ID de área programática
     * @param areaId ID del área programática
     * @return Lista de proyectos asociados al área programática
     */
    List<Proyecto> findByAreaProgramaticaId(Long areaId);

    /**
     * Busca proyectos por estado
     * @param estado Estado del proyecto
     * @return Lista de proyectos con el estado especificado
     */
    List<Proyecto> findByEstado(EstadoProyecto estado);

    /**
     * Busca proyectos por país y área programática
     * @param paisId ID del país
     * @param areaId ID del área programática
     * @return Lista de proyectos que coinciden con ambos criterios
     */
    List<Proyecto> findByPaisIdAndAreaProgramaticaId(Long paisId, Long areaId);

    /**
     * Busca proyectos por país y estado
     * @param paisId ID del país
     * @param estado Estado del proyecto
     * @return Lista de proyectos que coinciden con ambos criterios
     */
    List<Proyecto> findByPaisIdAndEstado(Long paisId, EstadoProyecto estado);

    /**
     * Busca proyectos por área programática y estado
     * @param areaId ID del área programática
     * @param estado Estado del proyecto
     * @return Lista de proyectos que coinciden con ambos criterios
     */
    List<Proyecto> findByAreaProgramaticaIdAndEstado(Long areaId, EstadoProyecto estado);

    /**
     * Busca proyectos por nombre (insensible a mayúsculas/minúsculas)
     * @param nombre Nombre o parte del nombre del proyecto
     * @return Lista de proyectos que coinciden con el criterio
     */
    List<Proyecto> findByNombreContainingIgnoreCase(String nombre);

    /**
     * Busca un proyecto por nombre exacto
     * @param nombre Nombre exacto del proyecto
     * @return Optional con el proyecto si existe
     */
    Optional<Proyecto> findByNombre(String nombre);

    /**
     * Busca proyectos con presupuesto dentro de un rango
     * @param presupuestoMin Presupuesto mínimo
     * @param presupuestoMax Presupuesto máximo
     * @return Lista de proyectos dentro del rango de presupuesto
     */
    List<Proyecto> findByPresupuestoBetween(Double presupuestoMin, Double presupuestoMax);

    /**
     * Busca proyectos con fecha de inicio posterior a la fecha especificada
     * @param fecha Fecha límite
     * @return Lista de proyectos que iniciaron después de la fecha especificada
     */
    List<Proyecto> findByFechaInicioAfter(LocalDate fecha);

    /**
     * Busca proyectos con fecha de fin anterior a la fecha especificada
     * @param fecha Fecha límite
     * @return Lista de proyectos que finalizaron antes de la fecha especificada
     */
    List<Proyecto> findByFechaFinBefore(LocalDate fecha);

    /**
     * Busca proyectos activos con paginación
     * @param pageable Configuración de paginación
     * @return Página de proyectos activos
     */
    Page<Proyecto> findByEstado(EstadoProyecto estado, Pageable pageable);

    /**
     * Consulta personalizada para obtener proyectos con información relacionada de país y área programática
     * @return Lista de proyectos con información completa
     */
    @Query("SELECT p FROM Proyecto p JOIN FETCH p.pais JOIN FETCH p.areaProgramatica")
    List<Proyecto> findAllWithDetails();

    /**
     * Consulta personalizada para obtener proyectos por país con información relacionada
     * @param paisId ID del país
     * @return Lista de proyectos del país especificado con información completa
     */
    @Query("SELECT p FROM Proyecto p JOIN FETCH p.pais JOIN FETCH p.areaProgramatica WHERE p.pais.id = :paisId")
    List<Proyecto> findByPaisIdWithDetails(@Param("paisId") Long paisId);

    /**
     * Consulta personalizada para obtener proyectos por área programática con información relacionada
     * @param areaId ID del área programática
     * @return Lista de proyectos del área programática especificada con información completa
     */
    @Query("SELECT p FROM Proyecto p JOIN FETCH p.pais JOIN FETCH p.areaProgramatica WHERE p.areaProgramatica.id = :areaId")
    List<Proyecto> findByAreaProgramaticaIdWithDetails(@Param("areaId") Long areaId);

    /**
     * Consulta personalizada para obtener el presupuesto total de todos los proyectos
     * @return Suma de todos los presupuestos de proyectos activos
     */
    @Query("SELECT COALESCE(SUM(p.presupuesto), 0) FROM Proyecto p WHERE p.estado = com.flm.sistema_gestion_flm.model.enums.EstadoProyecto.ACTIVO")
    Double getPresupuestoTotal();

    /**
     * Consulta personalizada para obtener el presupuesto total por país
     * @param paisId ID del país
     * @return Suma de presupuestos de proyectos activos del país especificado
     */
    @Query("SELECT COALESCE(SUM(p.presupuesto), 0) FROM Proyecto p WHERE p.pais.id = :paisId AND p.estado = com.flm.sistema_gestion_flm.model.enums.EstadoProyecto.ACTIVO")
    Double getPresupuestoTotalByPaisId(@Param("paisId") Long paisId);

    /**
     * Consulta personalizada para obtener el presupuesto total por área programática
     * @param areaId ID del área programática
     * @return Suma de presupuestos de proyectos activos del área programática especificada
     */
    @Query("SELECT COALESCE(SUM(p.presupuesto), 0) FROM Proyecto p WHERE p.areaProgramatica.id = :areaId AND p.estado = com.flm.sistema_gestion_flm.model.enums.EstadoProyecto.ACTIVO")
    Double getPresupuestoTotalByAreaId(@Param("areaId") Long areaId);

    /**
     * Consulta personalizada para obtener estadísticas de proyectos por estado
     * @return Lista de objetos con conteo de proyectos por estado
     */
    @Query("SELECT p.estado, COUNT(p) FROM Proyecto p GROUP BY p.estado")
    List<Object[]> countProyectosByEstado();

    /**
     * Consulta personalizada para verificar si existe un proyecto con el mismo nombre, excluyendo un ID específico
     * @param nombre Nombre a verificar
     * @param id ID a excluir (para operaciones de actualización)
     * @return Verdadero si existe otro proyecto con el mismo nombre
     */
    @Query("SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END FROM Proyecto p WHERE p.nombre = :nombre AND p.id <> :id")
    Boolean existsByNombreExcludingId(@Param("nombre") String nombre, @Param("id") Long id);
}