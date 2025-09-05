package com.flm.sistema_gestion_flm.model.enums;

/**
 * Enumeración que representa los posibles roles de usuario en el sistema
 */
public enum RolUsuario {
    ADMINISTRADOR("Administrador", "Acceso completo al sistema"),
    COORDINADOR("Coordinador", "Gestión de proyectos y reportes"),
    VISUALIZADOR("Visualizador", "Solo consulta de información"),
    CAPTURISTA("Capturista", "Captura de datos en formularios"),
    EVALUADOR("Evaluador", "Evaluación de proyectos e indicadores");

    private final String nombre;
    private final String descripcion;

    RolUsuario(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return nombre;
    }
}