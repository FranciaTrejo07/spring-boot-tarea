package com.flm.sistema_gestion_flm.controller;


import com.flm.sistema_gestion_flm.model.entity.AreaProgramatica;
import com.flm.sistema_gestion_flm.service.AreaProgramaticaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/areas-programaticas")
@CrossOrigin(origins = "*")
@Tag(name = "Gestión de Áreas Programáticas", description = "API para la gestión de áreas programáticas de la FLM")
public class AreaProgramaticaController {

    private final AreaProgramaticaService areaProgramaticaService;

    @Autowired
    public AreaProgramaticaController(AreaProgramaticaService areaProgramaticaService) {
        this.areaProgramaticaService = areaProgramaticaService;
    }

    @Operation(summary = "Obtener todas las áreas programáticas", description = "Recupera la lista completa de áreas programáticas disponibles")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Áreas programáticas recuperadas exitosamente"),
            @ApiResponse(responseCode = "204", description = "No hay áreas programáticas registradas"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping
    public ResponseEntity<List<AreaProgramatica>> obtenerTodasAreas() {
        try {
            List<AreaProgramatica> areas = areaProgramaticaService.obtenerTodas();

            if (areas.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(areas, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(summary = "Obtener área programática por ID", description = "Recupera un área programática específica por su identificador único")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Área programática encontrada"),
            @ApiResponse(responseCode = "404", description = "Área programática no encontrada"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/{id}")
    public ResponseEntity<AreaProgramatica> obtenerAreaPorId(
            @Parameter(description = "ID del área programática a recuperar", example = "1", required = true)
            @PathVariable Long id) {

        Optional<AreaProgramatica> area = areaProgramaticaService.obtenerPorId(id);
        return area.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Obtener áreas por tipo", description = "Recupera áreas programáticas filtradas por tipo")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Áreas programáticas encontradas"),
            @ApiResponse(responseCode = "204", description = "No hay áreas programáticas del tipo especificado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<AreaProgramatica>> obtenerAreasPorTipo(
            @Parameter(description = "Tipo de área programática", example = "PROTECCION_COHESION_SOCIAL", required = true,
                    schema = @Schema(allowableValues = {"PROTECCION_COHESION_SOCIAL", "MEDIOS_VIDA_CLIMA_RESILIENTES", "SERVICIOS_CALIDAD"}))
            @PathVariable String tipo) {

        try {
            List<AreaProgramatica> areas = areaProgramaticaService.obtenerPorTipo(tipo);

            if (areas.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(areas, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(summary = "Crear nueva área programática", description = "Añade una nueva área programática al sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Área programática creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos del área programática inválidos"),
            @ApiResponse(responseCode = "409", description = "Ya existe un área programática con ese nombre"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping
    public ResponseEntity<AreaProgramatica> crearArea(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos del área programática a crear", required = true,
                    content = @Content(schema = @Schema(implementation = AreaProgramatica.class))
            )
            @Valid @RequestBody AreaProgramatica areaProgramatica) {

        try {
            if (areaProgramaticaService.existePorNombre(areaProgramatica.getNombre())) {
                return new ResponseEntity<>(null, HttpStatus.CONFLICT);
            }

            AreaProgramatica nuevaArea = areaProgramaticaService.crear(areaProgramatica);
            return new ResponseEntity<>(nuevaArea, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(summary = "Actualizar área programática existente", description = "Actualiza la información de un área programática existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Área programática actualizada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos del área programática inválidos"),
            @ApiResponse(responseCode = "404", description = "Área programática no encontrada"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PutMapping("/{id}")
    public ResponseEntity<AreaProgramatica> actualizarArea(
            @Parameter(description = "ID del área programática a actualizar", example = "1", required = true)
            @PathVariable Long id,

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos actualizados del área programática", required = true,
                    content = @Content(schema = @Schema(implementation = AreaProgramatica.class))
            )
            @Valid @RequestBody AreaProgramatica areaProgramatica) {

        try {
            Optional<AreaProgramatica> areaExistente = areaProgramaticaService.obtenerPorId(id);
            if (areaExistente.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

            AreaProgramatica areaActualizada = areaProgramaticaService.actualizar(id, areaProgramatica);
            return new ResponseEntity<>(areaActualizada, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(summary = "Eliminar área programática", description = "Elimina un área programática existente del sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Área programática eliminada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Área programática no encontrada"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarArea(
            @Parameter(description = "ID del área programática a eliminar", example = "1", required = true)
            @PathVariable Long id) {

        try {
            if (!areaProgramaticaService.existePorId(id)) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

            areaProgramaticaService.eliminar(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
