package org.kiedygramy.backend.exception.service.problem;

import org.kiedygramy.backend.exception.domain.problem.ApplicationProblem;
import org.kiedygramy.backend.exception.domain.problem.ProblemResponse;
import org.springframework.http.HttpStatus;

import java.net.URI;

public abstract class KeyStoreProblem {

    public static final ApplicationProblem KEY_STORE_INTERNAL_PROBLEM = getKeyStoreProblem();

    private static ApplicationProblem getKeyStoreProblem() {
        return ProblemResponse.builder()
                              .withType(URI.create("key-store-internal-problem"))
                              .withTitle("Key store encountered unexpected error")
                              .withMessage("Key store encountered internal exception")
                              .withStatus(HttpStatus.INTERNAL_SERVER_ERROR.value())
                              .build();
    }
}
