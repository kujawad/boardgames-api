package org.kiedygramy.backend.exception.service.problem;

import org.kiedygramy.backend.exception.domain.problem.ApplicationProblem;
import org.kiedygramy.backend.exception.domain.problem.ProblemResponse;
import org.springframework.http.HttpStatus;

import java.net.URI;

public abstract class PublicKeyProblem {

    public static final ApplicationProblem PUBLIC_KEY_INTERNAL_PROBLEM = getPublicKeyProblem();

    private static ApplicationProblem getPublicKeyProblem() {
        return ProblemResponse.builder()
                              .withType(URI.create("public-key-internal-problem"))
                              .withTitle("Public key encountered unexpected error")
                              .withMessage("Public key encountered internal exception")
                              .withStatus(HttpStatus.INTERNAL_SERVER_ERROR.value())
                              .build();
    }
}
