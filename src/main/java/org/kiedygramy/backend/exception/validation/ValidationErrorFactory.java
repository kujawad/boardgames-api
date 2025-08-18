package org.kiedygramy.backend.exception.validation;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.hibernate.validator.internal.engine.path.PathImpl;
import org.springframework.data.mapping.PropertyReferenceException;
import org.springframework.util.StringUtils;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;

import java.util.List;

public final class ValidationErrorFactory {

    public static ValidationError create(final FieldError fieldError) {
        return ValidationError.builder()
                              .withMessageKey(MessageKeyMapper.map(fieldError.getCode()))
                              .withContextKey(fieldError.getField())
                              .withMessage(fieldError.getDefaultMessage())
                              .build();
    }

    public static ValidationError create(final ConstraintViolation<?> violation) {
        return ValidationError.builder()
                              .withMessageKey(MessageKeyMapper.map(violation.getConstraintDescriptor()
                                                                            .getAnnotation()
                                                                            .annotationType()
                                                                            .getSimpleName()))
                              .withContextKey(getPropertyName(violation))
                              .withMessage(violation.getMessage())
                              .build();
    }

    public static List<ValidationError> create(final List<ObjectError> errors) {
        return errors.stream()
                     .filter(violation -> violation instanceof FieldError)
                     .map(violation -> create((FieldError) violation))
                     .toList();
    }

    public static List<ValidationError> create(final ConstraintViolationException exception) {
        return exception.getConstraintViolations()
                        .stream()
                        .map(ValidationErrorFactory::create)
                        .toList();
    }

    public static ValidationError create(final PropertyReferenceException exception) {
        return ValidationError.builder()
                              .withMessageKey("unknown-parameter")
                              .withContextKey(exception.getPropertyName())
                              .withMessage(exception.getMessage())
                              .build();
    }

    private static String getPropertyName(final ConstraintViolation<?> constraintViolation) {
        final var constraintDescriptor = constraintViolation.getConstraintDescriptor();
        final var attributes = constraintDescriptor.getAttributes();
        final var name = (String) attributes.get("name");

        return StringUtils.hasText(name) ? name : resolvePathPropertyName(constraintViolation);
    }

    private static String resolvePathPropertyName(final ConstraintViolation<?> constraintViolation) {
        final var propertyPath = (PathImpl) constraintViolation.getPropertyPath();
        return propertyPath.getLeafNode()
                           .getName();
    }
}
