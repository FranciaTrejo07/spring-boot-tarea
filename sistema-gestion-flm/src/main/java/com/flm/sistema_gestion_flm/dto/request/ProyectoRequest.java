package com.flm.sistema_gestion_flm.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Data
@Schema(description = "Solicitud para creación o actualización de proyectos")
public class ProyectoRequest {

    @NotBlank(message = "El nombre del proyecto es obligatorio")
    @Size(max = 200, message = "El nombre no puede exceder los 200 caracteres")
    @Schema(description = "Nombre del proyecto", example = "Agricultura Sostenible en Honduras", required = true)
    private String nombre;

    @Size(max = 1000, message = "La descripción no puede exceder los 1000 caracteres")
    @Schema(description = "Descripción detallada del proyecto", example = "Proyecto para mejorar las técnicas agrícolas en comunidades rurales")
    private String descripcion;

    @DecimalMin(value = "0.0", inclusive = false, message = "El presupuesto debe ser mayor a 0")
    @Schema(description = "Presupuesto asignado al proyecto en USD", example = "150000.00", required = true)
    private Double presupuesto;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "La fecha de inicio es obligatoria")
    @Schema(description = "Fecha de inicio del proyecto", example = "2023-01-01", required = true)
    private LocalDate fechaInicio;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Schema(description = "Fecha estimada de finalización del proyecto", example = "2023-12-31")
    private LocalDate fechaFin;

    @NotNull(message = "El ID del país es obligatorio")
    @Schema(description = "ID del país donde se ejecuta el proyecto", example = "1", required = true)
    private Long paisId;

    @NotNull(message = "El ID del área programática es obligatorio")
    @Schema(description = "ID del área programática a la que pertenece el proyecto", example = "2", required = true)
    private Long areaProgramaticaId;

    @Schema(description = "Estado inicial del proyecto", example = "ACTIVO", defaultValue = "ACTIVO")
    private String estado = "ACTIVO";

    @Min(value = 0, message = "El número de beneficiarios directos no puede ser negativo")
    @Schema(description = "Número de beneficiarios directos estimados", example = "500")
    private Integer beneficiariosDirectos;

    @Min(value = 0, message = "El número de beneficiarios indirectos no puede ser negativo")
    @Schema(description = "Número de beneficiarios indirectos estimados", example = "1500")
    private Integer beneficiariosIndirectos;
}
