package com.flm.sistema_gestion_flm.controller;

import com.flm.sistema_gestion_flm.dto.request.ProyectoRequest;
import com.flm.sistema_gestion_flm.dto.response.ProyectoResponse;
import com.flm.sistema_gestion_flm.model.entity.Proyecto;
import com.flm.sistema_gestion_flm.service.ProyectoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/proyectos")
@CrossOrigin(origins = "*")
@Tag(name = "Gestión de Proyectos", description = "API para la gestión integral de proyectos de la FLM")
public class ProyectoController {
    private final ProyectoService proyectoService;

    @Autowired
    public ProyectoController(ProyectoService proyectoService) {
        this.proyectoService = proyectoService;
    }

    @Operation(
            summary = "Búsqueda avanzada de proyectos",
            description = "Permite buscar proyectos utilizando múltiples criterios de filtrado con soporte para paginación, ordenamiento y filtros específicos"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Búsqueda exitosa",
                    content = @Content(schema = @Schema(implementation = ProyectoResponse.class))),
            @ApiResponse(responseCode = "204", description = "No se encontraron resultados"),
            @ApiResponse(responseCode = "400", description = "Parámetros de búsqueda inválidos"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/buscar")
    public ResponseEntity<Map<String, Object>> buscarProyectos(
            @Parameter(description = "Nombre o parte del nombre del proyecto", example = "Agricultura")
            @RequestParam(required = false) String nombre,

            @Parameter(description = "ID del país para filtrar", example = "1")
            @RequestParam(required = false) Long paisId,

            @Parameter(description = "ID del área programática para filtrar", example = "2")
            @RequestParam(required = false) Long areaId,

            @Parameter(description = "Estado del proyecto", example = "ACTIVO",
                    schema = @Schema(allowableValues = {"ACTIVO", "COMPLETADO", "CANCELADO", "EN_PAUSA"}))
            @RequestParam(required = false) String estado,

            @Parameter(description = "Presupuesto mínimo del proyecto", example = "10000.00")
            @RequestParam(required = false) Double presupuestoMin,

            @Parameter(description = "Presupuesto máximo del proyecto", example = "500000.00")
            @RequestParam(required = false) Double presupuestoMax,

            @Parameter(description = "Número de página (0-based)", example = "0")
            @RequestParam(defaultValue = "0") @Min(0) int page,

            @Parameter(description = "Tamaño de la página", example = "10")
            @RequestParam(defaultValue = "10") @Min(1) int size,

            @Parameter(description = "Campo para ordenar los resultados", example = "nombre",
                    schema = @Schema(allowableValues = {"nombre", "presupuesto", "fechaInicio", "fechaFin"}))
            @RequestParam(defaultValue = "nombre") String sortBy,

            @Parameter(description = "Dirección de ordenamiento", example = "asc",
                    schema = @Schema(allowableValues = {"asc", "desc"}))
            @RequestParam(defaultValue = "asc") String direction) {
        try {

            Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ?
                    Sort.Direction.DESC : Sort.Direction.ASC;
            Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sortBy));

            Page<Proyecto> paginaProyectos = proyectoService.buscarProyectosConFiltros(
                    nombre, paisId, areaId, estado, presupuestoMin, presupuestoMax, pageable
            );

            Map<String, Object> response = new HashMap<>();
            response.put("proyectos", paginaProyectos.getContent());
            response.put("paginaActual", paginaProyectos.getNumber());
            response.put("totalItems", paginaProyectos.getTotalElements());
            response.put("totalPaginas", paginaProyectos.getTotalPages());
            response.put("ultima", paginaProyectos.isLast());
            response.put("primera", paginaProyectos.isFirst());

            if (paginaProyectos.isEmpty()) {
                return new ResponseEntity<>(response, HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (IllegalArgumentException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("mensaje", "Parámetros de búsqueda inválidos: " + e.getMessage());
            errorResponse.put("status", HttpStatus.BAD_REQUEST.value());
            return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("mensaje", "Error al realizar la búsqueda: " + e.getMessage());
            errorResponse.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
            return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(summary = "Obtener proyecto por ID", description = "Recupera un proyecto específico por su identificador único")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Proyecto encontrado"),
            @ApiResponse(responseCode = "404", description = "Proyecto no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Proyecto> obtenerProyectoPorId(
            @Parameter(description = "ID del proyecto a recuperar", example = "1", required = true)
            @PathVariable Long id) {

        Optional<Proyecto> proyecto = proyectoService.obtenerPorId(id);
        return proyecto.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Crear nuevo proyecto", description = "Crea un nuevo proyecto en el sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Proyecto creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos del proyecto inválidos"),
            @ApiResponse(responseCode = "409", description = "Ya existe un proyecto con ese nombre"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping
    public ResponseEntity<Proyecto> crearProyecto(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos del proyecto a crear", required = true,
                    content = @Content(schema = @Schema(implementation = ProyectoRequest.class))
            )
            @Valid @RequestBody ProyectoRequest proyectoRequest) {

        try {
            if (proyectoService.existePorNombre(proyectoRequest.getNombre())) {
                return new ResponseEntity<>(null, HttpStatus.CONFLICT);
            }

            Proyecto nuevoProyecto = proyectoService.crear(proyectoRequest);
            return new ResponseEntity<>(nuevoProyecto, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(summary = "Actualizar proyecto existente", description = "Actualiza la información de un proyecto existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Proyecto actualizado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos del proyecto inválidos"),
            @ApiResponse(responseCode = "404", description = "Proyecto no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Proyecto> actualizarProyecto(
            @Parameter(description = "ID del proyecto a actualizar", example = "1", required = true)
            @PathVariable Long id,

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos actualizados del proyecto", required = true,
                    content = @Content(schema = @Schema(implementation = ProyectoRequest.class))
            )
            @Valid @RequestBody ProyectoRequest proyectoRequest) {

        try {
            Optional<Proyecto> proyectoExistente = proyectoService.obtenerPorId(id);
            if (proyectoExistente.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

            Proyecto proyectoActualizado = proyectoService.actualizar(id, proyectoRequest);
            return new ResponseEntity<>(proyectoActualizado, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(summary = "Eliminar proyecto", description = "Elimina un proyecto existente del sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Proyecto eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Proyecto no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProyecto(
            @Parameter(description = "ID del proyecto a eliminar", example = "1", required = true)
            @PathVariable Long id) {

        try {
            if (!proyectoService.existePorId(id)) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

            proyectoService.eliminar(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping
    public ResponseEntity<HttpStatus> deleteAllProyectos() {
        try {
            proyectoService.deleteAll();
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(summary = "Obtener proyectos por país", description = "Recupera todos los proyectos asociados a un país específico")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Proyectos encontrados"),
            @ApiResponse(responseCode = "204", description = "No hay proyectos para el país especificado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/pais/{paisId}")
    public ResponseEntity<List<Proyecto>> obtenerProyectosPorPais(
            @Parameter(description = "ID del país", example = "1", required = true)
            @PathVariable Long paisId) {

        try {
            List<Proyecto> proyectos = proyectoService.obtenerPorPais(paisId);

            if (proyectos.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(proyectos, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/area/{areaId}")
    public ResponseEntity<List<Proyecto>> getProyectosByAreaProgramatica(@PathVariable("areaId") Long areaId) {
        try {
            List<Proyecto> proyectos = proyectoService.findByAreaProgramatica(areaId);

            if (proyectos.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(proyectos, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(summary = "Obtener proyectos activos", description = "Recupera todos los proyectos con estado ACTIVO")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Proyectos activos encontrados"),
            @ApiResponse(responseCode = "204", description = "No hay proyectos activos"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/activos")
    public ResponseEntity<List<Proyecto>> obtenerProyectosActivos() {
        try {
            List<Proyecto> proyectos = proyectoService.obtenerActivos();

            if (proyectos.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(proyectos, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/fecha")
    public ResponseEntity<List<Proyecto>> getProyectosByFechaRange(
            @RequestParam String fechaInicio,
            @RequestParam String fechaFin) {
        try {
            List<Proyecto> proyectos = proyectoService.findByFechaRange(fechaInicio, fechaFin);

            if (proyectos.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(proyectos, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(summary = "Obtener estadísticas de proyectos", description = "Recupera estadísticas agregadas de todos los proyectos")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Estadísticas recuperadas exitosamente"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/estadisticas")
    public ResponseEntity<Map<String, Object>> obtenerEstadisticas() {
        try {
            Map<String, Object> estadisticas = proyectoService.obtenerEstadisticas();
            return new ResponseEntity<>(estadisticas, HttpStatus.OK);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("mensaje", "Error al obtener estadísticas: " + e.getMessage());
            return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}

