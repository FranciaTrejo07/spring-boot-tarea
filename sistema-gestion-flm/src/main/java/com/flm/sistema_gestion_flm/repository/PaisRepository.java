package com.flm.sistema_gestion_flm.repository;

import com.flm.sistema_gestion_flm.model.entity.Pais;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la gestión de países
 * Proporciona métodos para operaciones CRUD y consultas personalizadas
 */
@Repository
public interface PaisRepository extends JpaRepository<Pais, Long> {

    /**
     * Busca un país por su nombre exacto
     * @param nombre Nombre del país
     * @return Optional con el país si existe
     */
    Optional<Pais> findByNombre(String nombre);

    /**
     * Busca países que contengan en su nombre el texto proporcionado (insensible a mayúsculas/minúsculas)
     * @param nombre Texto a buscar en el nombre
     * @return Lista de países que coinciden con el criterio
     */
    List<Pais> findByNombreContainingIgnoreCase(String nombre);

    /**
     * Busca países por código
     * @param codigo Código del país
     * @return Optional con el país si existe
     */
    Optional<Pais> findByCodigo(String codigo);

    /**
     * Busca países activos
     * @param activo Estado de activación
     * @return Lista de países según su estado de activación
     */
    List<Pais> findByActivo(Boolean activo);

    /**
     * Cuenta el número total de países activos
     * @return Número de países activos
     */
    Long countByActivoTrue();

    /**
     * Consulta personalizada para obtener países con sus proyectos relacionados
     * @return Lista de países con información de proyectos
     */
    @Query("SELECT p FROM Pais p LEFT JOIN FETCH p.proyectos WHERE p.activo = true")
    List<Pais> findAllWithProyectos();

    /**
     * Consulta personalizada para contar proyectos por país
     * @param paisId ID del país
     * @return Número de proyectos asociados al país
     */
    @Query("SELECT COUNT(p) FROM Proyecto p WHERE p.pais.id = :paisId")
    Long countProyectosByPaisId(@Param("paisId") Long paisId);

    /**
     * Consulta personalizada para obtener estadísticas de proyectos por país
     * @return Lista de objetos con estadísticas de proyectos por país
     */
    @Query("SELECT p.nombre, COUNT(proy), COALESCE(SUM(proy.presupuesto), 0) " +
            "FROM Pais p LEFT JOIN p.proyectos proy " +
            "WHERE p.activo = true " +
            "GROUP BY p.id, p.nombre")
    List<Object[]> findProyectosStatsByPais();

    /**
     * Consulta personalizada para verificar si existe un país con el mismo nombre, excluyendo un ID específico
     * @param nombre Nombre a verificar
     * @param id ID a excluir (para operaciones de actualización)
     * @return Verdadero si existe otro país con el mismo nombre
     */
    @Query("SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END FROM Pais p WHERE p.nombre = :nombre AND p.id <> :id")
    Boolean existsByNombreExcludingId(@Param("nombre") String nombre, @Param("id") Long id);

    /**
     * Consulta personalizada para verificar si existe un país con el mismo código, excluyendo un ID específico
     * @param codigo Código a verificar
     * @param id ID a excluir (para operaciones de actualización)
     * @return Verdadero si existe otro país con el mismo código
     */
    @Query("SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END FROM Pais p WHERE p.codigo = :codigo AND p.id <> :id")
    Boolean existsByCodigoExcludingId(@Param("codigo") String codigo, @Param("id") Long id);
}