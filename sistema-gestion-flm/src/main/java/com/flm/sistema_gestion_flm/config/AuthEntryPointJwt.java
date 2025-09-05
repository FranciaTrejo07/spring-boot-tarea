package com.flm.sistema_gestion_flm.config;

import com.flm.sistema_gestion_flm.dto.response.JwtResponse;
import com.flm.sistema_gestion_flm.dto.request.LoginRequest;
import com.flm.sistema_gestion_flm.dto.response.MessageResponse;
import com.flm.sistema_gestion_flm.dto.request.SignupRequest;
import com.flm.sistema_gestion_flm.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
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

@RestController
@RequestMapping("/api/v1/auth")
@CrossOrigin(origins = "*")
@Tag(name = "Autenticación", description = "API para la autenticación y gestión de usuarios")
public class AuthController {

    private final AuthService authService;

    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @Operation(summary = "Autenticar usuario", description = "Inicia sesión de un usuario en el sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Autenticación exitosa",
                    content = @Content(schema = @Schema(implementation = JwtResponse.class))),
            @ApiResponse(responseCode = "401", description = "Credenciales inválidas"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping("/login")
    public ResponseEntity<JwtResponse> autenticarUsuario(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Credenciales de autenticación", required = true,
                    content = @Content(schema = @Schema(implementation = LoginRequest.class))
            )
            @Valid @RequestBody LoginRequest loginRequest) {

        return ResponseEntity.ok(authService.autenticarUsuario(loginRequest));
    }

    @Operation(summary = "Registrar nuevo usuario", description = "Crea una nueva cuenta de usuario en el sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Usuario registrado exitosamente",
                    content = @Content(schema = @Schema(implementation = MessageResponse.class))),
            @ApiResponse(responseCode = "400", description = "Datos de registro inválidos"),
            @ApiResponse(responseCode = "409", description = "El nombre de usuario o email ya existe"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping("/registro")
    public ResponseEntity<MessageResponse> registrarUsuario(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos de registro del usuario", required = true,
                    content = @Content(schema = @Schema(implementation = SignupRequest.class))
            )
            @Valid @RequestBody SignupRequest signUpRequest) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(authService.registrarUsuario(signUpRequest));
    }

    @Operation(summary = "Cerrar sesión", description = "Invalida el token JWT actual del usuario")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Sesión cerrada exitosamente"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping("/logout")
    public ResponseEntity<MessageResponse> cerrarSesion(
            @RequestHeader("Authorization") String authHeader) {

        return ResponseEntity.ok(authService.cerrarSesion(authHeader));
    }

    @Operation(summary = "Refrescar token", description = "Genera un nuevo token JWT válido")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Token refrescado exitosamente"),
            @ApiResponse(responseCode = "401", description = "Token inválido o expirado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping("/refresh-token")
    public ResponseEntity<JwtResponse> refrescarToken() {
        return refrescarToken(null);
    }

    @Operation(summary = "Refrescar token", description = "Genera un nuevo token JWT válido")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Token refrescado exitosamente"),
            @ApiResponse(responseCode = "401", description = "Token inválido o expirado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping("/refresh-token")
    public ResponseEntity<JwtResponse> refrescarToken(
            @RequestHeader("Authorization") String authHeader) {

        return ResponseEntity.ok(authService.refrescarToken(authHeader));
    }
}