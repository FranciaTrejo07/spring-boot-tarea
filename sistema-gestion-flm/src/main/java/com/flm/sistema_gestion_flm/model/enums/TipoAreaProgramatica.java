package com.flm.sistema_gestion_flm.model.enums;

/**
 * Enumeración que representa los tipos de áreas programáticas de la FLM
 */
public enum TipoAreaProgramatica {
    PROTECCION_COHESION_SOCIAL("Protección y Cohesión Social",
            "Programas de protección social y fortalecimiento comunitario"),
    MEDIOS_VIDA_CLIMA_RESILIENTES("Medios de Vida y Clima Resilientes",
            "Programas de desarrollo económico y adaptación al cambio climático"),
    SERVICIOS_CALIDAD("Servicios de Calidad",
            "Programas de mejora en servicios básicos y calidad de vida");

    private final String nombre;
    private final String descripcion;

    TipoAreaProgramatica(String nombre, String descripcion) {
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