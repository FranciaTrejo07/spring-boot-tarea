package com.flm.sistema_gestion_flm.dto.response;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(description = "Respuesta genérica para operaciones del sistema")
public class MessageResponse {

    @Schema(description = "Código de estado de la operación", example = "200")
    private int status;

    @Schema(description = "Mensaje descriptivo del resultado de la operación", example = "Proyecto creado exitosamente")
    private String message;

    @Schema(description = "Información adicional sobre la operación", example = "ID del proyecto creado: 15")
    private String details;

    @Schema(description = "Marca de tiempo de la respuesta", example = "2023-05-15T10:30:45.123Z")
    private String timestamp;

    public MessageResponse(int status, String message) {
        this.status = status;
        this.message = message;
        this.timestamp = java.time.Instant.now().toString();
    }

    public MessageResponse(int status, String message, String details) {
        this(status, message);
        this.details = details;
    }
}
