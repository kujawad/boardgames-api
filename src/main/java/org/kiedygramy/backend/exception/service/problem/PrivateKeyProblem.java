package org.kiedygramy.backend.exception.service.problem;

import org.kiedygramy.backend.exception.domain.problem.ApplicationProblem;
import org.kiedygramy.backend.exception.domain.problem.ProblemResponse;
import org.springframework.http.HttpStatus;

import java.net.URI;

public abstract class PrivateKeyProblem {

    public static final ApplicationProblem PRIVATE_KEY_INTERNAL_PROBLEM = getPrivateKeyProblem();

    private static ApplicationProblem getPrivateKeyProblem() {
        return ProblemResponse.builder()
                              .withType(URI.create("private-key-internal-problem"))
                              .withTitle("Private key encountered unexpected error")
                              .withMessage("Private key encountered internal exception")
                              .withStatus(HttpStatus.INTERNAL_SERVER_ERROR.value())
                              .build();
    }
}
