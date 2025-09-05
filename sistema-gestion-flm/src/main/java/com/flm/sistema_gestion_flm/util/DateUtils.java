package com.flm.sistema_gestion_flm.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateUtils {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern(AppConstants.DATE_FORMAT);
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern(AppConstants.DATE_TIME_FORMAT);

    /**
     * Convierte una cadena a LocalDate
     */
    public static LocalDate stringToDate(String dateString) {
        try {
            return LocalDate.parse(dateString, DATE_FORMATTER);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Formato de fecha inválido: " + dateString +
                    ". El formato esperado es: " + AppConstants.DATE_FORMAT);
        }
    }

    /**
     * Convierte una cadena a LocalDateTime
     */
    public static LocalDateTime stringToDateTime(String dateTimeString) {
        try {
            return LocalDateTime.parse(dateTimeString, DATE_TIME_FORMATTER);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Formato de fecha/hora inválido: " + dateTimeString +
                    ". El formato esperado es: " + AppConstants.DATE_TIME_FORMAT);
        }
    }

    /**
     * Convierte LocalDate a cadena
     */
    public static String dateToString(LocalDate date) {
        return date.format(DATE_FORMATTER);
    }

    /**
     * Convierte LocalDateTime a cadena
     */
    public static String dateTimeToString(LocalDateTime dateTime) {
        return dateTime.format(DATE_TIME_FORMATTER);
    }

    /**
     * Verifica si una fecha está dentro de un rango
     */
    public static boolean isDateInRange(LocalDate date, LocalDate startDate, LocalDate endDate) {
        return !date.isBefore(startDate) && !date.isAfter(endDate);
    }

    /**
     * Obtiene la fecha actual
     */
    public static LocalDate getCurrentDate() {
        return LocalDate.now();
    }

    /**
     * Obtiene la fecha y hora actual
     */
    public static LocalDateTime getCurrentDateTime() {
        return LocalDateTime.now();
    }

    /**
     * Calcula la diferencia en días entre dos fechas
     */
    public static long daysBetween(LocalDate startDate, LocalDate endDate) {
        return java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate);
    }

    /**
     * Valida si una cadena tiene el formato de fecha correcto
     */
    public static boolean isValidDate(String dateString) {
        try {
            LocalDate.parse(dateString, DATE_FORMATTER);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}