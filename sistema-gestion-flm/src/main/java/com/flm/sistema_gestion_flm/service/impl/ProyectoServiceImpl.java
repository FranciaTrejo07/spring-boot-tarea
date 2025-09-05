package com.flm.sistema_gestion_flm.service.impl;

import com.flm.sistema_gestion_flm.model.entity.Proyecto;
import com.flm.sistema_gestion_flm.model.enums.EstadoProyecto;
import com.flm.sistema_gestion_flm.repository.ProyectoRepository;
import com.flm.sistema_gestion_flm.service.ProyectoService;
import com.flm.sistema_gestion_flm.specification.ProyectoSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Implementación del servicio para la gestión de proyectos
 */
@Service
@Transactional
public class ProyectoServiceImpl implements ProyectoService {

    private static final Logger logger = LoggerFactory.getLogger(ProyectoServiceImpl.class);

    private final ProyectoRepository proyectoRepository;

    @Autowired
    public ProyectoServiceImpl(ProyectoRepository proyectoRepository) {
        this.proyectoRepository = proyectoRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Proyecto> buscarProyectosConFiltros(String nombre, Long paisId, Long areaId,
                                                    String estado, Double presupuestoMin, Double presupuestoMax,
                                                    Pageable pageable) {
        logger.debug("Buscando proyectos con filtros: nombre={}, paisId={}, areaId={}, estado={}, presupuestoMin={}, presupuestoMax={}",
                nombre, paisId, areaId, estado, presupuestoMin, presupuestoMax);

        Specification<Proyecto> spec = ProyectoSpecification.conCriterios(
                nombre, paisId, areaId, estado, presupuestoMin, presupuestoMax
        );

        return proyectoRepository.findAll(spec, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Proyecto> obtenerTodos() {
        logger.debug("Obteniendo todos los proyectos");
        return proyectoRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Proyecto> obtenerPorId(Long id) {
        logger.debug("Obteniendo proyecto con ID: {}", id);
        return proyectoRepository.findById(id);
    }

    @Override
    public Proyecto crear(Proyecto proyecto) {
        logger.debug("Creando nuevo proyecto: {}", proyecto.getNombre());

        if (proyectoRepository.findByNombre(proyecto.getNombre()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un proyecto con el nombre: " + proyecto.getNombre());
        }

        return proyectoRepository.save(proyecto);
    }

    @Override
    public Proyecto actualizar(Long id, Proyecto proyecto) {
        logger.debug("Actualizando proyecto con ID: {}", id);

        Proyecto proyectoExistente = proyectoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Proyecto no encontrado con ID: " + id));

        // Verificar si el nombre ya existe en otro proyecto
        if (!proyectoExistente.getNombre().equals(proyecto.getNombre()) &&
                proyectoRepository.findByNombre(proyecto.getNombre()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un proyecto con el nombre: " + proyecto.getNombre());
        }

        proyectoExistente.setNombre(proyecto.getNombre());
        proyectoExistente.setDescripcion(proyecto.getDescripcion());
        proyectoExistente.setPresupuesto(proyecto.getPresupuesto());
        proyectoExistente.setFechaInicio(proyecto.getFechaInicio());
        proyectoExistente.setFechaFin(proyecto.getFechaFin());
        proyectoExistente.setPais(proyecto.getPais());
        proyectoExistente.setAreaProgramatica(proyecto.getAreaProgramatica());
        proyectoExistente.setEstado(proyecto.getEstado());
        proyectoExistente.setBeneficiariosDirectos(proyecto.getBeneficiariosDirectos());
        proyectoExistente.setBeneficiariosIndirectos(proyecto.getBeneficiariosIndirectos());

        return proyectoRepository.save(proyectoExistente);
    }

    @Override
    public void eliminar(Long id) {
        logger.debug("Eliminando proyecto con ID: {}", id);

        if (!proyectoRepository.existsById(id)) {
            throw new IllegalArgumentException("Proyecto no encontrado con ID: " + id);
        }

        proyectoRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Proyecto> obtenerPorPais(Long paisId) {
        logger.debug("Obteniendo proyectos por país ID: {}", paisId);
        return proyectoRepository.findByPaisId(paisId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Proyecto> obtenerPorAreaProgramatica(Long areaId) {
        logger.debug("Obteniendo proyectos por área programática ID: {}", areaId);
        return proyectoRepository.findByAreaProgramaticaId(areaId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Proyecto> obtenerPorPaisYAreaProgramatica(Long paisId, Long areaProgramaticaId) {
        logger.debug("Obteniendo proyectos por país ID: {} y área programática ID: {}", paisId, areaProgramaticaId);
        return proyectoRepository.findByPaisIdAndAreaProgramaticaId(paisId, areaProgramaticaId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Proyecto> obtenerPorEstado(EstadoProyecto estado) {
        logger.debug("Obteniendo proyectos por estado: {}", estado);
        return proyectoRepository.findByEstado(estado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Proyecto> obtenerActivos() {
        logger.debug("Obteniendo proyectos activos");
        return proyectoRepository.findByEstado(EstadoProyecto.ACTIVO);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existePorNombre(String nombre) {
        return proyectoRepository.findByNombre(nombre).isPresent();
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existePorId(Long id) {
        return proyectoRepository.existsById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Object obtenerEstadisticas() {
        logger.debug("Obteniendo estadísticas de proyectos");

        Map<String, Object> estadisticas = new HashMap<>();

        // Total de proyectos
        Long totalProyectos = proyectoRepository.count();
        estadisticas.put("totalProyectos", totalProyectos);

        // Presupuesto total
        Double presupuestoTotal = proyectoRepository.getPresupuestoTotal();
        estadisticas.put("presupuestoTotal", presupuestoTotal);

        // Proyectos por estado
        List<Object[]> proyectosPorEstado = proyectoRepository.countProyectosByEstado();
        for (Object[] estadoCount : proyectosPorEstado) {
            EstadoProyecto estado = (EstadoProyecto) estadoCount[0];
            Long count = (Long) estadoCount[1];
            estadisticas.put("total" + estado.name(), count);
        }

        return estadisticas;
    }

    @Override
    public Proyecto cambiarEstado(Long id, EstadoProyecto estado) {
        logger.debug("Cambiando estado del proyecto con ID: {} a {}", id, estado);

        Proyecto proyecto = proyectoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Proyecto no encontrado con ID: " + id));

        proyecto.setEstado(estado);
        return proyectoRepository.save(proyecto);
    }

    @Override
    public Proyecto actualizarAvance(Long id, Double porcentajeAvance) {
        logger.debug("Actualizando avance del proyecto con ID: {} a {}%", id, porcentajeAvance);

        if (porcentajeAvance < 0 || porcentajeAvance > 100) {
            throw new IllegalArgumentException("El porcentaje de avance debe estar entre 0 y 100");
        }

        Proyecto proyecto = proyectoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Proyecto no encontrado con ID: " + id));

        proyecto.setPorcentajeAvance(porcentajeAvance);

        // Si el avance es 100%, marcar como completado
        if (porcentajeAvance == 100 && proyecto.getEstado() != EstadoProyecto.COMPLETADO) {
            proyecto.setEstado(EstadoProyecto.COMPLETADO);
        }

        return proyectoRepository.save(proyecto);
    }
}