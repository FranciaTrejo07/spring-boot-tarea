package com.flm.sistema_gestion_flm.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.flm.sistema_gestion_flm.model.Pais;
import com.flm.sistema_gestion_flm.model.AreaProgramatica;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Objeto de Transferencia de Datos para la gestión de proyectos")
public class ProyectoDTO {

    @Schema(description = "Identificador único del proyecto", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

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

    @NotNull(message = "El país es obligatorio")
    @Schema(description = "País donde se ejecuta el proyecto", required = true)
    private Pais pais;

    @NotNull(message = "El área programática es obligatoria")
    @Schema(description = "Área programática a la que pertenece el proyecto", required = true)
    private AreaProgramatica areaProgramatica;

    @Schema(description = "Estado actual del proyecto", example = "ACTIVO", allowableValues = {"ACTIVO", "COMPLETADO", "CANCELADO", "EN_PAUSA"})
    private String estado;

    @Schema(description = "Indicadores de impacto del proyecto", accessMode = Schema.AccessMode.READ_ONLY)
    private String indicadoresImpacto;

    @Schema(description = "Número de beneficiarios directos estimados", example = "500")
    private Integer beneficiariosDirectos;

    @Schema(description = "Número de beneficiarios indirectos estimados", example = "1500")
    private Integer beneficiariosIndirectos;

    @Schema(description = "Porcentaje de avance del proyecto", example = "75.5", accessMode = Schema.AccessMode.READ_ONLY)
    private Double porcentajeAvance;
}
