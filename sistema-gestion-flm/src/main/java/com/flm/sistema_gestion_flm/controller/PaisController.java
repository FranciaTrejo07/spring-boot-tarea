package com.flm.sistema_gestion_flm.controller;


import com.flm.sistema_gestion_flm.model.entity.Pais;
import com.flm.sistema_gestion_flm.service.PaisService;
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
@RequestMapping("/api/v1/paises")
@CrossOrigin(origins = "*")
@Tag(name = "Gestión de Países", description = "API para la gestión de países donde opera la FLM")
public class PaisController {

    private final PaisService paisService;

    @Autowired
    public PaisController(PaisService paisService) {
        this.paisService = paisService;
    }

    @Operation(summary = "Obtener todos los países", description = "Recupera la lista completa de países disponibles")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Países recuperados exitosamente"),
            @ApiResponse(responseCode = "204", description = "No hay países registrados"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping
    public ResponseEntity<List<Pais>> obtenerTodosPaises() {
        try {
            List<Pais> paises = paisService.obtenerTodos();

            if (paises.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(paises, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(summary = "Obtener país por ID", description = "Recupera un país específico por su identificador único")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "País encontrado"),
            @ApiResponse(responseCode = "404", description = "País no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Pais> obtenerPaisPorId(
            @Parameter(description = "ID del país a recuperar", example = "1", required = true)
            @PathVariable Long id) {

        Optional<Pais> pais = paisService.obtenerPorId(id);
        return pais.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Crear nuevo país", description = "Añade un nuevo país al sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "País creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos del país inválidos"),
            @ApiResponse(responseCode = "409", description = "Ya existe un país con ese nombre"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping
    public ResponseEntity<Pais> crearPais(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos del país a crear", required = true,
                    content = @Content(schema = @Schema(implementation = Pais.class))
            )
            @Valid @RequestBody Pais pais) {

        try {
            if (paisService.existePorNombre(pais.getNombre())) {
                return new ResponseEntity<>(null, HttpStatus.CONFLICT);
            }

            Pais nuevoPais = paisService.crear(pais);
            return new ResponseEntity<>(nuevoPais, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(summary = "Actualizar país existente", description = "Actualiza la información de un país existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "País actualizado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos del país inválidos"),
            @ApiResponse(responseCode = "404", description = "País no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Pais> actualizarPais(
            @Parameter(description = "ID del país a actualizar", example = "1", required = true)
            @PathVariable Long id,

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos actualizados del país", required = true,
                    content = @Content(schema = @Schema(implementation = Pais.class))
            )
            @Valid @RequestBody Pais pais) {

        try {
            Optional<Pais> paisExistente = paisService.obtenerPorId(id);
            if (paisExistente.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

            Pais paisActualizado = paisService.actualizar(id, pais);
            return new ResponseEntity<>(paisActualizado, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Operation(summary = "Eliminar país", description = "Elimina un país existente del sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "País eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "País no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPais(
            @Parameter(description = "ID del país a eliminar", example = "1", required = true)
            @PathVariable Long id) {

        try {
            if (!paisService.existePorId(id)) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

            paisService.eliminar(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
