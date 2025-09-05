package com.flm.sistema_gestion_flm.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Configuración de Swagger/OpenAPI para documentación automática de la API
 * Incluye información de la API, esquemas de seguridad y configuración de servidores
 */
@Configuration
public class SwaggerConfig {
    @Value("${app.version:1.0.0}")
    private String appVersion;

    @Value("${app.environment:development}")
    private String environment;

    @Value("${server.servlet.context-path:/}")
    private String contextPath;

    @Bean
    public OpenAPI customOpenAPI() {
        final String securitySchemeName = "bearerAuth";

        return new OpenAPI()
                .info(new Info()
                        .title("Sistema de Gestión FLM - API REST")
                        .version(appVersion)
                        .description("Documentación de la API REST para el Sistema de Gestión de Proyectos de la Federación Luterana Mundial en Centroamérica")
                        .termsOfService("https://www.federacionluterana.org/terminos")
                        .contact(new Contact()
                                .name("Soporte Técnico FLM")
                                .url("https://www.federacionluterana.org/soporte")
                                .email("soporte.tecnico@flm.org"))
                        .license(new License()
                                .name("Licencia FLM")
                                .url("https://www.federacionluterana.org/licencia")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080" + contextPath)
                                .description("Servidor de desarrollo"),
                        new Server()
                                .url("https://api.flm-centroamerica.org" + contextPath)
                                .description("Servidor de producción")
                ))
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName,
                                new SecurityScheme()
                                        .name(securitySchemeName)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .description("Ingrese el token JWT obtenido del endpoint de autenticación")));
    }
}
