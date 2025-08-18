package org.kiedygramy.backend.exception.domain.problem.jwt;

import lombok.EqualsAndHashCode;
import org.kiedygramy.backend.exception.domain.problem.ApplicationProblem;
import org.kiedygramy.backend.exception.domain.problem.ProblemResponse;
import org.springframework.http.HttpStatus;

import java.net.URI;

@EqualsAndHashCode
public class JwtProblem {

    public static final ApplicationProblem JWT_EXPIRED_PROBLEM = getJwtExpiredProblem();

    private static ApplicationProblem getJwtExpiredProblem() {
        return ProblemResponse.builder()
                              .withType(URI.create("jwt-expired-problem"))
                              .withTitle("JWT has expired")
                              .withMessage("JWT has expired")
                              .withStatus(HttpStatus.FORBIDDEN.value())
                              .build();
    }
}
