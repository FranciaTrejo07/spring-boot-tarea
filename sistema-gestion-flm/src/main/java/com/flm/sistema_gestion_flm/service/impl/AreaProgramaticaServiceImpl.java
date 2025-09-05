package com.flm.sistema_gestion_flm.service.impl;

import com.flm.sistema_gestion_flm.model.entity.AreaProgramatica;
import com.flm.sistema_gestion_flm.model.enums.TipoAreaProgramatica;
import com.flm.sistema_gestion_flm.repository.AreaProgramaticaRepository;
import com.flm.sistema_gestion_flm.service.AreaProgramaticaService;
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
 * Implementación del servicio para la gestión de áreas programáticas
 */
@Service
@Transactional
public class AreaProgramaticaServiceImpl implements AreaProgramaticaService {

    private static final Logger logger = LoggerFactory.getLogger(AreaProgramaticaServiceImpl.class);

    private final AreaProgramaticaRepository areaProgramaticaRepository;

    @Autowired
    public AreaProgramaticaServiceImpl(AreaProgramaticaRepository areaProgramaticaRepository) {
        this.areaProgramaticaRepository = areaProgramaticaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<AreaProgramatica> obtenerTodas() {
        logger.debug("Obteniendo todas las áreas programáticas");
        return areaProgramaticaRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AreaProgramatica> obtenerPorId(Long id) {
        logger.debug("Obteniendo área programática con ID: {}", id);
        return areaProgramaticaRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AreaProgramatica> obtenerPorTipo(TipoAreaProgramatica tipo) {
        logger.debug("Obteniendo áreas programáticas por tipo: {}", tipo);
        return areaProgramaticaRepository.findByTipo(tipo);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AreaProgramatica> obtenerActivas() {
        logger.debug("Obteniendo áreas programáticas activas");
        return areaProgramaticaRepository.findByActivo(true);
    }

    @Override
    public AreaProgramatica crear(AreaProgramatica areaProgramatica) {
        logger.debug("Creando nueva área programática: {}", areaProgramatica.getNombre());

        if (areaProgramaticaRepository.findByNombre(areaProgramatica.getNombre()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un área programática con el nombre: " + areaProgramatica.getNombre());
        }

        return areaProgramaticaRepository.save(areaProgramatica);
    }

    @Override
    public AreaProgramatica actualizar(Long id, AreaProgramatica areaProgramatica) {
        logger.debug("Actualizando área programática con ID: {}", id);

        AreaProgramatica areaExistente = areaProgramaticaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Área programática no encontrada con ID: " + id));

        // Verificar si el nombre ya existe en otra área programática
        if (!areaExistente.getNombre().equals(areaProgramatica.getNombre()) &&
                areaProgramaticaRepository.findByNombre(areaProgramatica.getNombre()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un área programática con el nombre: " + areaProgramatica.getNombre());
        }

        areaExistente.setNombre(areaProgramatica.getNombre());
        areaExistente.setDescripcion(areaProgramatica.getDescripcion());
        areaExistente.setTipo(areaProgramatica.getTipo());

        return areaProgramaticaRepository.save(areaExistente);
    }

    @Override
    public void eliminar(Long id) {
        logger.debug("Eliminando área programática con ID: {}", id);

        AreaProgramatica areaProgramatica = areaProgramaticaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Área programática no encontrada con ID: " + id));

        // Verificar si hay proyectos asociados
        Long countProyectos = areaProgramaticaRepository.countProyectosByAreaId(id);
        if (countProyectos > 0) {
            throw new IllegalStateException("No se puede eliminar el área programática porque tiene " + countProyectos + " proyectos asociados");
        }

        areaProgramaticaRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existePorNombre(String nombre) {
        return areaProgramaticaRepository.findByNombre(nombre).isPresent();
    }

    @Override
    @Transactional(readOnly = true)
    public Object obtenerEstadisticas() {
        logger.debug("Obteniendo estadísticas de áreas programáticas");

        Map<String, Object> estadisticas = new HashMap<>();

        // Total de áreas programáticas
        Long totalAreas = areaProgramaticaRepository.count();
        estadisticas.put("totalAreas", totalAreas);

        // Áreas activas
        Long areasActivas = areaProgramaticaRepository.countByActivoTrue();
        estadisticas.put("areasActivas", areasActivas);

        // Conteo por tipo
        for (TipoAreaProgramatica tipo : TipoAreaProgramatica.values()) {
            Long count = (long) areaProgramaticaRepository.findByTipo(tipo).size();
            estadisticas.put("total" + tipo.name(), count);
        }

        return estadisticas;
    }

    @Override
    public AreaProgramatica cambiarEstado(Long id, Boolean activo) {
        logger.debug("Cambiando estado del área programática con ID: {} a {}", id, activo);

        AreaProgramatica areaProgramatica = areaProgramaticaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Área programática no encontrada con ID: " + id));

        areaProgramatica.setActivo(activo);
        return areaProgramaticaRepository.save(areaProgramatica);
    }
}