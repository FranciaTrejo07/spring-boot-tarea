package com.flm.sistema_gestion_flm.model.enums;

/**
 * Enumeración que representa los posibles estados de un proyecto
 */
public enum EstadoProyecto {
    ACTIVO("Activo", "Proyecto en ejecución"),
    COMPLETADO("Completado", "Proyecto finalizado exitosamente"),
    CANCELADO("Cancelado", "Proyecto cancelado antes de su finalización"),
    EN_PAUSA("En pausa", "Proyecto temporalmente suspendido"),
    PLANIFICACION("Planificación", "Proyecto en fase de planificación"),
    EVALUACION("Evaluación", "Proyecto en fase de evaluación final");

    private final String nombre;
    private final String descripcion;

    EstadoProyecto(String nombre, String descripcion) {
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