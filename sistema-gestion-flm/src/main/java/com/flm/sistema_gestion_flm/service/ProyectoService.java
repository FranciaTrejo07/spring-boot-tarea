package com.flm.sistema_gestion_flm.service;

import com.flm.sistema_gestion_flm.model.entity.Proyecto;
import com.flm.sistema_gestion_flm.model.enums.EstadoProyecto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * Interfaz de servicio para la gestión de proyectos
 * Define las operaciones disponibles para la gestión de proyectos
 */
public interface ProyectoService {

    boolean isNombreUnique(String nombre);
    /**
     * Busca proyectos con múltiples criterios de filtrado
     * @param nombre Nombre o parte del nombre del proyecto
     * @param paisId ID del país para filtrar
     * @param areaId ID del área programática para filtrar
     * @param estado Estado del proyecto
     * @param presupuestoMin Presupuesto mínimo
     * @param presupuestoMax Presupuesto máximo
     * @param pageable Configuración de paginación
     * @return Página de proyectos que coinciden con los criterios
     */
    Page<Proyecto> buscarProyectosConFiltros(String nombre, Long paisId, Long areaId,
                                             String estado, Double presupuestoMin, Double presupuestoMax,
                                             Pageable pageable);

    /**
     * Obtiene todos los proyectos
     * @return Lista de todos los proyectos
     */
    List<Proyecto> obtenerTodos();

    /**
     * Obtiene un proyecto por su ID
     * @param id ID del proyecto
     * @return Optional con el proyecto si existe
     */
    Optional<Proyecto> obtenerPorId(Long id);

    /**
     * Crea un nuevo proyecto
     * @param proyecto Proyecto a crear
     * @return Proyecto creado
     */
    Proyecto crear(Proyecto proyecto);

    /**
     * Actualiza un proyecto existente
     * @param id ID del proyecto a actualizar
     * @param proyecto Datos actualizados del proyecto
     * @return Proyecto actualizado
     */
    Proyecto actualizar(Long id, Proyecto proyecto);

    /**
     * Elimina un proyecto
     * @param id ID del proyecto a eliminar
     */
    void eliminar(Long id);

    /**
     * Obtiene proyectos por país
     * @param paisId ID del país
     * @return Lista de proyectos del país especificado
     */
    List<Proyecto> obtenerPorPais(Long paisId);

    /**
     * Obtiene proyectos por área programática
     * @param areaId ID del área programática
     * @return Lista de proyectos del área programática especificada
     */
    List<Proyecto> obtenerPorAreaProgramatica(Long areaId);

    /**
     * Obtiene proyectos por país y área programática
     * @param paisId ID del país
     * @param areaProgramaticaId ID del área programática
     * @return Lista de proyectos que coinciden con ambos criterios
     */
    List<Proyecto> obtenerPorPaisYAreaProgramatica(Long paisId, Long areaProgramaticaId);

    /**
     * Obtiene proyectos por estado
     * @param estado Estado del proyecto
     * @return Lista de proyectos con el estado especificado
     */
    List<Proyecto> obtenerPorEstado(EstadoProyecto estado);

    /**
     * Obtiene proyectos activos
     * @return Lista de proyectos activos
     */
    List<Proyecto> obtenerActivos();

    /**
     * Verifica si existe un proyecto con el nombre especificado
     * @param nombre Nombre a verificar
     * @return true si existe un proyecto con ese nombre
     */
    static boolean existePorNombre(String nombre);

    /**
     * Verifica si existe un proyecto con el ID especificado
     * @param id ID a verificar
     * @return true si existe un proyecto con ese ID
     */
    boolean existePorId(Long id);

    /**
     * Obtiene estadísticas de proyectos
     * @return Objeto con estadísticas de proyectos
     */
    Object obtenerEstadisticas();

    /**
     * Cambia el estado de un proyecto
     * @param id ID del proyecto
     * @param estado Nuevo estado del proyecto
     * @return Proyecto actualizado
     */
    Proyecto cambiarEstado(Long id, EstadoProyecto estado);

    /**
     * Actualiza el porcentaje de avance de un proyecto
     * @param id ID del proyecto
     * @param porcentajeAvance Nuevo porcentaje de avance
     * @return Proyecto actualizado
     */
    Proyecto actualizarAvance(Long id, Double porcentajeAvance);

    List<Proyecto> findByFechaRange(String fechaInicio, String fechaFin);
}