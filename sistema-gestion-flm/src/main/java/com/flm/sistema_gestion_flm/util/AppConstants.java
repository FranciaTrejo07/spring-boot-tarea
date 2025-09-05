package com.flm.sistema_gestion_flm.util;

public class AppConstants {

    // Constantes de paginación
    public static final String DEFAULT_PAGE_NUMBER = "0";
    public static final String DEFAULT_PAGE_SIZE = "10";
    public static final String DEFAULT_SORT_BY = "id";
    public static final String DEFAULT_SORT_DIRECTION = "asc";

    // Formatos de fecha
    public static final String DATE_FORMAT = "yyyy-MM-dd";
    public static final String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";

    // Roles del sistema
    public static final String ROLE_ADMIN = "ADMIN";
    public static final String ROLE_USER = "USER";

    // Estados de proyectos
    public static final String ESTADO_ACTIVO = "ACTIVO";
    public static final String ESTADO_PENDIENTE = "PENDIENTE";
    public static final String ESTADO_COMPLETADO = "COMPLETADO";
    public static final String ESTADO_CANCELADO = "CANCELADO";

    // Mensajes de validación
    public static final String MSG_CAMPO_OBLIGATORIO = "Este campo es obligatorio";
    public static final String MSG_FORMATO_INVALIDO = "Formato inválido";
    public static final String MSG_VALOR_INVALIDO = "Valor inválido";

    // Configuración de archivos
    public static final long MAX_FILE_SIZE = 10485760; // 10MB
    public static final String[] ALLOWED_FILE_TYPES = {"pdf", "doc", "docx", "xls", "xlsx"};
}