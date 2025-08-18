package org.kiedygramy.backend.exception.domain.problem;

import java.net.URI;
import java.util.Map;
import java.util.function.Consumer;

public interface Problem {

    URI getType();

    String getTitle();

    Integer getStatus();

    String getMessage();

    Map<String, Object> getExtensions();

    default void ifTypePresent(final Consumer<String> action) {
        final var type = getType();
        if (type != null) {
            action.accept(type.toString());
        }
    }

}
