package com.flm.sistema_gestion_flm.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = UniqueNameValidator.class)
@Target({ElementType.FIELD, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface UniqueName {
    String message() default "El nombre ya existe en el sistema";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}