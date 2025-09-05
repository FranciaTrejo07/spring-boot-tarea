package com.flm.sistema_gestion_flm.dto.response;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.flm.sistema_gestion_flm.model.entity.Pais;
import com.flm.sistema_gestion_flm.model.entity.AreaProgramatica;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Respuesta detallada con información de proyecto")
public class ProyectoResponse {

    @Schema(description = "Identificador único del proyecto", example = "1")
    private Long id;

    @Schema(description = "Nombre del proyecto", example = "Agricultura Sostenible en Honduras")
    private String nombre;

    @Schema(description = "Descripción detallada del proyecto", example = "Proyecto para mejorar las técnicas agrícolas en comunidades rurales")
    private String descripcion;

    @Schema(description = "Presupuesto asignado al proyecto en USD", example = "150000.00")
    private Double presupuesto;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Schema(description = "Fecha de inicio del proyecto", example = "2023-01-01")
    private LocalDate fechaInicio;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Schema(description = "Fecha estimada de finalización del proyecto", example = "2023-12-31")
    private LocalDate fechaFin;

    @Schema(description = "País donde se ejecuta el proyecto")
    private Pais pais;

    @Schema(description = "Área programática a la que pertenece el proyecto")
    private AreaProgramatica areaProgramatica;

    @Schema(description = "Estado actual del proyecto", example = "ACTIVO")
    private String estado;

    @Schema(description = "Número de beneficiarios directos estimados", example = "500")
    private Integer beneficiariosDirectos;

    @Schema(description = "Número de beneficiarios indirectos estimados", example = "1500")
    private Integer beneficiariosIndirectos;

    @Schema(description = "Porcentaje de avance del proyecto", example = "75.5")
    private Double porcentajeAvance;

    @Schema(description = "Fecha de creación del registro del proyecto", example = "2023-01-15T10:30:45.123Z")
    private String fechaCreacion;

    @Schema(description = "Fecha de la última actualización del proyecto", example = "2023-05-15T14:22:18.456Z")
    private String fechaActualizacion;

    @Schema(description = "Usuario que creó el proyecto", example = "juan.perez")
    private String creadoPor;

    @Schema(description = "Usuario que realizó la última actualización", example = "maria.gonzalez")
    private String actualizadoPor;
}
