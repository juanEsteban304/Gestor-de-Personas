package co.com.ceiba.adnceiba.infrastructure.adapter.in.rest.validation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = SanitizedValidator.class)
@Documented
public @interface Sanitized {
    public static final String MENSAJE_INFORMATIVO = "El campo contiene estructuras o etiquetas HTML no permitidas";
    String message() default MENSAJE_INFORMATIVO;
    Class<?>[] groups() default {};
    Class<? extends Payload>[] classes() default {};
}