package com.flm.sistema_gestion_flm.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.flm.sistema_gestion_flm.service.ProyectoService;

/**
 * Validator que verifica si un nombre de proyecto es único en el sistema.
 * Se utiliza en conjunto con la anotación @UniqueName para validar
 * que no exista otro proyecto con el mismo nombre.
 */
@Component
public class UniqueNameValidator implements ConstraintValidator<UniqueName, String> {

    @Autowired
    private ProyectoService proyectoService;

    private String message;

    @Override
    public void initialize(UniqueName constraintAnnotation) {
        this.message = constraintAnnotation.message();
    }

    @Override
    public boolean isValid(String nombre, ConstraintValidatorContext context) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return true; // La validación de empty/null se maneja con otras anotaciones
        }

        boolean isUnique = proyectoService.isNombreUnique(nombre);

        if (!isUnique) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(message)
                    .addConstraintViolation();
        }

        return isUnique;
    }
}