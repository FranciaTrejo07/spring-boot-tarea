package com.flm.sistema_gestion_flm.repository;

import com.flm.sistema_gestion_flm.model.entity.Proyecto;
import com.flm.sistema_gestion_flm.model.enums.EstadoProyecto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Clase de pruebas para el repositorio de Proyectos
 * Utiliza DataJpaTest para pruebas de integración con la base de datos
 */
@DataJpaTest
@ActiveProfiles("test")
public class ProyectoRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private ProyectoRepository proyectoRepository;

    @Test
    public void whenFindById_thenReturnProyecto() {
        // given
        Proyecto proyecto = new Proyecto();
        proyecto.setNombre("Proyecto de Test");
        proyecto.setPresupuesto(100000.0);
        proyecto.setFechaInicio(LocalDate.now());
        proyecto.setEstado(EstadoProyecto.ACTIVO);

        entityManager.persist(proyecto);
        entityManager.flush();

        // when
        Optional<Proyecto> found = proyectoRepository.findById(proyecto.getId());

        // then
        assertThat(found.isPresent()).isTrue();
        assertThat(found.get().getNombre()).isEqualTo(proyecto.getNombre());
    }

    @Test
    public void whenFindByNombre_thenReturnProyecto() {
        // given
        String nombreProyecto = "Proyecto de Agricultura Sostenible";
        Proyecto proyecto = new Proyecto();
        proyecto.setNombre(nombreProyecto);
        proyecto.setPresupuesto(150000.0);
        proyecto.setFechaInicio(LocalDate.now());
        proyecto.setEstado(EstadoProyecto.ACTIVO);

        entityManager.persist(proyecto);
        entityManager.flush();

        // when
        Optional<Proyecto> found = proyectoRepository.findByNombre(nombreProyecto);

        // then
        assertThat(found.isPresent()).isTrue();
        assertThat(found.get().getNombre()).isEqualTo(nombreProyecto);
    }

    @Test
    public void whenFindByEstado_thenReturnProyectos() {
        // given
        Proyecto proyecto1 = new Proyecto();
        proyecto1.setNombre("Proyecto Activo 1");
        proyecto1.setPresupuesto(100000.0);
        proyecto1.setFechaInicio(LocalDate.now());
        proyecto1.setEstado(EstadoProyecto.ACTIVO);

        Proyecto proyecto2 = new Proyecto();
        proyecto2.setNombre("Proyecto Completado 1");
        proyecto2.setPresupuesto(200000.0);
        proyecto2.setFechaInicio(LocalDate.now().minusMonths(6));
        proyecto2.setEstado(EstadoProyecto.COMPLETADO);

        entityManager.persist(proyecto1);
        entityManager.persist(proyecto2);
        entityManager.flush();

        // when
        List<Proyecto> activos = proyectoRepository.findByEstado(EstadoProyecto.ACTIVO);
        List<Proyecto> completados = proyectoRepository.findByEstado(EstadoProyecto.COMPLETADO);

        // then
        assertThat(activos).hasSize(1);
        assertThat(completados).hasSize(1);
        assertThat(activos.get(0).getEstado()).isEqualTo(EstadoProyecto.ACTIVO);
        assertThat(completados.get(0).getEstado()).isEqualTo(EstadoProyecto.COMPLETADO);
    }

    @Test
    public void whenFindByEstadoWithPagination_thenReturnPage() {
        // given
        for (int i = 0; i < 10; i++) {
            Proyecto proyecto = new Proyecto();
            proyecto.setNombre("Proyecto " + i);
            proyecto.setPresupuesto(100000.0 + i * 10000);
            proyecto.setFechaInicio(LocalDate.now().plusMonths(i));
            proyecto.setEstado(EstadoProyecto.ACTIVO);
            entityManager.persist(proyecto);
        }
        entityManager.flush();

        // when
        Pageable pageable = PageRequest.of(0, 5);
        Page<Proyecto> proyectoPage = proyectoRepository.findByEstado(EstadoProyecto.ACTIVO, pageable);

        // then
        assertThat(proyectoPage.getContent()).hasSize(5);
        assertThat(proyectoPage.getTotalElements()).isEqualTo(10);
        assertThat(proyectoPage.getTotalPages()).isEqualTo(2);
    }

    @Test
    public void whenFindByNombreContainingIgnoreCase_thenReturnProyectos() {
        // given
        Proyecto proyecto1 = new Proyecto();
        proyecto1.setNombre("Proyecto de Agricultura Sostenible");
        proyecto1.setPresupuesto(150000.0);
        proyecto1.setFechaInicio(LocalDate.now());
        proyecto1.setEstado(EstadoProyecto.ACTIVO);

        Proyecto proyecto2 = new Proyecto();
        proyecto2.setNombre("Proyecto de Educación Ambiental");
        proyecto2.setPresupuesto(120000.0);
        proyecto2.setFechaInicio(LocalDate.now());
        proyecto2.setEstado(EstadoProyecto.ACTIVO);

        entityManager.persist(proyecto1);
        entityManager.persist(proyecto2);
        entityManager.flush();

        // when
        List<Proyecto> found = proyectoRepository.findByNombreContainingIgnoreCase("agricultura");

        // then
        assertThat(found).hasSize(1);
        assertThat(found.get(0).getNombre()).containsIgnoringCase("agricultura");
    }

    @Test
    public void whenExistsByNombreExcludingId_thenReturnBoolean() {
        // given
        Proyecto proyecto1 = new Proyecto();
        proyecto1.setNombre("Proyecto Existente");
        proyecto1.setPresupuesto(100000.0);
        proyecto1.setFechaInicio(LocalDate.now());
        proyecto1.setEstado(EstadoProyecto.ACTIVO);

        Proyecto proyecto2 = new Proyecto();
        proyecto2.setNombre("Otro Proyecto");
        proyecto2.setPresupuesto(200000.0);
        proyecto2.setFechaInicio(LocalDate.now());
        proyecto2.setEstado(EstadoProyecto.ACTIVO);

        entityManager.persist(proyecto1);
        entityManager.persist(proyecto2);
        entityManager.flush();

        // when
        Boolean exists = proyectoRepository.existsByNombreExcludingId("Proyecto Existente", proyecto2.getId());

        // then
        assertThat(exists).isTrue();
    }
}