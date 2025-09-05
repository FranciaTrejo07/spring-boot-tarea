package com.flm.sistema_gestion_flm.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
@Schema(description = "Respuesta de autenticación con token JWT")
public class JwtResponse {

    @Schema(description = "Token JWT para autenticación en solicitudes posteriores", example = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...")
    private String token;

    @Schema(description = "Tipo del token", example = "Bearer", defaultValue = "Bearer")
    private String type = "Bearer";

    @Schema(description = "Identificador único del usuario autenticado", example = "1")
    private Long id;

    @Schema(description = "Nombre de usuario autenticado", example = "juan.perez")
    private String username;

    @Schema(description = "Correo electrónico del usuario autenticado", example = "juan.perez@flm.org")
    private String email;

    @Schema(description = "Nombre completo del usuario autenticado", example = "Juan Pérez")
    private String nombreCompleto;

    @Schema(description = "Roles asignados al usuario autenticado", example = "[\"COORDINADOR\"]")
    private List<String> roles;

    @Schema(description = "País asignado al usuario para gestionar proyectos", example = "Honduras")
    private String paisAsignado;

    @Schema(description = "Tiempo de expiración del token en milisegundos", example = "3600000")
    private Long expirationTime;
}
