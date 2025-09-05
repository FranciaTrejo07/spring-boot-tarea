package com.flm.sistema_gestion_flm.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.*;

@Data
@Schema(description = "Solicitud de registro de nuevo usuario")
public class SignupRequest {

    @NotBlank(message = "El nombre de usuario es obligatorio")
    @Size(min = 3, max = 20, message = "El nombre de usuario debe tener entre 3 y 20 caracteres")
    @Schema(description = "Nombre de usuario único para el sistema", example = "juan.perez", required = true)
    private String username;

    @NotBlank(message = "El correo electrónico es obligatorio")
    @Size(max = 50, message = "El correo electrónico no puede exceder los 50 caracteres")
    @Email(message = "El formato del correo electrónico no es válido")
    @Schema(description = "Correo electrónico del usuario", example = "juan.perez@flm.org", required = true)
    private String email;

    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 8, max = 40, message = "La contraseña debe tener entre 8 y 40 caracteres")
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$",
            message = "La contraseña debe contener al menos una mayúscula, una minúscula, un número y un carácter especial")
    @Schema(description = "Contraseña del usuario", example = "Password123!", required = true)
    private String password;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 50, message = "El nombre no puede exceder los 50 caracteres")
    @Schema(description = "Nombre real del usuario", example = "Juan", required = true)
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(max = 50, message = "El apellido no puede exceder los 50 caracteres")
    @Schema(description = "Apellido real del usuario", example = "Pérez", required = true)
    private String apellido;

    @Schema(description = "Rol del usuario en el sistema", example = "COORDINADOR", allowableValues = {"ADMINISTRADOR", "COORDINADOR", "VISUALIZADOR"})
    private String rol;

    @Schema(description = "País asignado al usuario para gestionar proyectos", example = "Honduras")
    private String paisAsignado;
}
