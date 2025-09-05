package com.flm.sistema_gestion_flm.util;

import java.util.regex.Pattern;

public class ValidationUtils {

    // Patrones de validación
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^[+]?[0-9]{10,15}$");
    private static final Pattern ONLY_LETTERS_PATTERN =
            Pattern.compile("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$");
    private static final Pattern ONLY_NUMBERS_PATTERN =
            Pattern.compile("^[0-9]+$");
    private static final Pattern ALPHANUMERIC_PATTERN =
            Pattern.compile("^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s]+$");

    /**
     * Valida si una cadena es un email válido
     */
    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * Valida si una cadena es un número de teléfono válido
     */
    public static boolean isValidPhone(String phone) {
        return phone != null && PHONE_PATTERN.matcher(phone).matches();
    }

    /**
     * Valida si una cadena contiene solo letras y espacios
     */
    public static boolean containsOnlyLetters(String text) {
        return text != null && ONLY_LETTERS_PATTERN.matcher(text).matches();
    }

    /**
     * Valida si una cadena contiene solo números
     */
    public static boolean containsOnlyNumbers(String text) {
        return text != null && ONLY_NUMBERS_PATTERN.matcher(text).matches();
    }

    /**
     * Valida si una cadena es alfanumérica (letras, números y espacios)
     */
    public static boolean isAlphanumeric(String text) {
        return text != null && ALPHANUMERIC_PATTERN.matcher(text).matches();
    }

    /**
     * Valida si una cadena está vacía o es nula
     */
    public static boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }

    /**
     * Valida si un objeto es nulo
     */
    public static boolean isNull(Object obj) {
        return obj == null;
    }

    /**
     * Valida la longitud de una cadena
     */
    public static boolean isValidLength(String text, int min, int max) {
        if (text == null) return false;
        int length = text.trim().length();
        return length >= min && length <= max;
    }

    /**
     * Valida si un número está dentro de un rango
     */
    public static boolean isInRange(Number value, Number min, Number max) {
        if (value == null) return false;
        double doubleValue = value.doubleValue();
        return doubleValue >= min.doubleValue() && doubleValue <= max.doubleValue();
    }

    /**
     * Valida si un número es positivo
     */
    public static boolean isPositive(Number value) {
        return value != null && value.doubleValue() > 0;
    }

    /**
     * Valida si un número es no negativo
     */
    public static boolean isNonNegative(Number value) {
        return value != null && value.doubleValue() >= 0;
    }
}