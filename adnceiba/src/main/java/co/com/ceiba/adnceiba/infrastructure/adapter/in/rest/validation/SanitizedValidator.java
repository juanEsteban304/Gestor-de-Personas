package co.com.ceiba.adnceiba.infrastructure.adapter.in.rest.validation;

import java.util.regex.Pattern;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class SanitizedValidator implements ConstraintValidator<Sanitized, String> {
    
    private static final Pattern HTML_PATTERN = Pattern.compile("<[>]*>", Pattern.CASE_INSENSITIVE);

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.trim().isEmpty()) {
            return true;
        }
        return !HTML_PATTERN.matcher(value).find();
    }
}