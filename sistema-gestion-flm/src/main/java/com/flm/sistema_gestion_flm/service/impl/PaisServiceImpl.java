package com.flm.sistema_gestion_flm.service.impl;

import com.flm.sistema_gestion_flm.model.entity.Pais;
import com.flm.sistema_gestion_flm.repository.PaisRepository;
import com.flm.sistema_gestion_flm.service.PaisService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Implementación del servicio para la gestión de países
 */
@Service
@Transactional
public class PaisServiceImpl implements PaisService {

    private static final Logger logger = LoggerFactory.getLogger(PaisServiceImpl.class);

    private final PaisRepository paisRepository;

    @Autowired
    public PaisServiceImpl(PaisRepository paisRepository) {
        this.paisRepository = paisRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Pais> obtenerTodos() {
        logger.debug("Obteniendo todos los países");
        return paisRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Pais> obtenerPorId(Long id) {
        logger.debug("Obteniendo país con ID: {}", id);
        return paisRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Pais> obtenerActivos() {
        logger.debug("Obteniendo países activos");
        return paisRepository.findByActivo(true);
    }

    @Override
    public Pais crear(Pais pais) {
        logger.debug("Creando nuevo país: {}", pais.getNombre());

        if (paisRepository.findByNombre(pais.getNombre()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un país con el nombre: " + pais.getNombre());
        }

        if (pais.getCodigo() != null && paisRepository.findByCodigo(pais.getCodigo()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un país con el código: " + pais.getCodigo());
        }

        return paisRepository.save(pais);
    }

    @Override
    public Pais actualizar(Long id, Pais pais) {
        logger.debug("Actualizando país con ID: {}", id);

        Pais paisExistente = paisRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("País no encontrado con ID: " + id));

        // Verificar si el nombre ya existe en otro país
        if (!paisExistente.getNombre().equals(pais.getNombre()) &&
                paisRepository.findByNombre(pais.getNombre()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un país con el nombre: " + pais.getNombre());
        }

        // Verificar si el código ya existe en otro país
        if (pais.getCodigo() != null && !pais.getCodigo().equals(paisExistente.getCodigo()) &&
                paisRepository.findByCodigo(pais.getCodigo()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un país con el código: " + pais.getCodigo());
        }

        paisExistente.setNombre(pais.getNombre());
        paisExistente.setCodigo(pais.getCodigo());

        return paisRepository.save(paisExistente);
    }

    @Override
    public void eliminar(Long id) {
        logger.debug("Eliminando país con ID: {}", id);

        Pais pais = paisRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("País no encontrado con ID: " + id));

        // Verificar si hay proyectos asociados
        Long countProyectos = paisRepository.countProyectosByPaisId(id);
        if (countProyectos > 0) {
            throw new IllegalStateException("No se puede eliminar el país porque tiene " + countProyectos + " proyectos asociados");
        }

        paisRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existePorNombre(String nombre) {
        return paisRepository.findByNombre(nombre).isPresent();
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existePorCodigo(String codigo) {
        return paisRepository.findByCodigo(codigo).isPresent();
    }

    @Override
    @Transactional(readOnly = true)
    public Object obtenerEstadisticas() {
        logger.debug("Obteniendo estadísticas de países");

        Map<String, Object> estadisticas = new HashMap<>();

        // Total de países
        Long totalPaises = paisRepository.count();
        estadisticas.put("totalPaises", totalPaises);

        // Países activos
        Long paisesActivos = paisRepository.countByActivoTrue();
        estadisticas.put("paisesActivos", paisesActivos);

        // Estadísticas de proyectos por país
        List<Object[]> stats = paisRepository.findProyectosStatsByPais();
        for (Object[] stat : stats) {
            String nombrePais = (String) stat[0];
            Long countProyectos = (Long) stat[1];
            Double totalPresupuesto = (Double) stat[2];

            Map<String, Object> paisStats = new HashMap<>();
            paisStats.put("totalProyectos", countProyectos);
            paisStats.put("totalPresupuesto", totalPresupuesto);

            estadisticas.put(nombrePais, paisStats);
        }

        return estadisticas;
    }

    @Override
    public Pais cambiarEstado(Long id, Boolean activo) {
        logger.debug("Cambiando estado del país con ID: {} a {}", id, activo);

        Pais pais = paisRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("País no encontrado con ID: " + id));

        pais.setActivo(activo);
        return paisRepository.save(pais);
    }
}