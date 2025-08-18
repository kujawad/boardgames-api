package org.kiedygramy.backend.exception.handler.factory;

import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.util.StringUtils;

public final class HttpMessageNotReadableLogMessageFactory {

    public static String create(final HttpMessageNotReadableException exception) {
        final var cause = exception.getCause();
        final var builder = new StringBuilder("Validation failed for key '");

        if (cause instanceof final MismatchedInputException mismatchedInputException) {
            builder.append(getFieldName(mismatchedInputException));
        }
        builder.append("'");

        return builder.toString();
    }

    private static String getFieldName(final MismatchedInputException cause) {
        final var referenceList = cause.getPath();
        final var unknownParameter = "'unknown parameter'";
        if (!referenceList.isEmpty()) {
            final var reference = referenceList.get(0);
            final var name = reference.getFieldName();
            return StringUtils.hasText(name) ? name : unknownParameter;
        }
        return unknownParameter;
    }
}
