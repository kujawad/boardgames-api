package org.kiedygramy.backend.exception.domain.problem.jwt;

import org.kiedygramy.backend.exception.domain.problem.ApplicationProblem;
import org.kiedygramy.backend.exception.domain.problem.ProblemResponse;
import org.springframework.http.HttpStatus;

import java.net.URI;

public abstract class TokenProblem {

    public static final ApplicationProblem TOKEN_NOT_FOUND = getTokenNotFound();

    private static ApplicationProblem getTokenNotFound() {
        return ProblemResponse.builder()
                              .withType(URI.create("token-not-found"))
                              .withTitle("Token not found")
                              .withMessage("Token with provided content does not exists")
                              .withStatus(HttpStatus.NOT_FOUND.value())
                              .build();
    }
}
