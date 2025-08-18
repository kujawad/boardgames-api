package org.kiedygramy.backend.exception.handler.factory;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.hibernate.validator.internal.engine.path.PathImpl;
import org.springframework.util.StringUtils;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public final class ConstraintViolationLogMessageFactory {
    public static String create(final ConstraintViolationException exception) {
        final var violations = exception.getConstraintViolations();
        final var builder = new StringBuilder("Validation failed: ");
        builder.append("parameter errors (")
               .append(violations.size())
               .append(") on [");

        final var parameterErrors = getParameterErrors(violations);
        parameterErrors.forEach((key, value) -> builder.append("'")
                                                       .append(key)
                                                       .append("'(")
                                                       .append(value)
                                                       .append("), "));
        builder.delete(builder.length() - 2, builder.length());
        builder.append("]");
        return builder.toString();
    }

    private static Map<String, Integer> getParameterErrors(
            final Set<? extends ConstraintViolation<?>> constraintViolations) {
        final var parameterErrors = new HashMap<String, Integer>();
        constraintViolations.stream()
                            .map(ConstraintViolationLogMessageFactory::getPropertyName)
                            .forEach(propertyName -> {
                                final var errorSize = parameterErrors.getOrDefault(propertyName, 0);
                                parameterErrors.put(propertyName, errorSize + 1);
                            });
        return parameterErrors;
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