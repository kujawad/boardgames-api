package org.kiedygramy.backend.exception.domain.problem.auth;

import org.kiedygramy.backend.exception.domain.problem.ApplicationProblem;
import org.kiedygramy.backend.exception.domain.problem.ProblemResponse;
import org.springframework.http.HttpStatus;

import java.net.URI;

public abstract class AuthProblem {

    public static final ApplicationProblem MISSING_HEADER = getMissingHeader();
    public static final ApplicationProblem MALFORMED_TOKEN = getMalformedToken();
    public static final ApplicationProblem INVALID_TOKEN = getInvalidToken();
    public static final ApplicationProblem INVALID_ROLE = getInvalidRole();
    public static final ApplicationProblem NOT_LOGGED_IN = getNotLoggedIn();
    public static final ApplicationProblem MARKED_FOR_REMOVAL = getMarkedForRemoval();

    private static ApplicationProblem getMarkedForRemoval() {
        return ProblemResponse.builder()
                              .withType(URI.create("user-marked-for-removal"))
                              .withTitle("Unauthorized")
                              .withMessage("User marked for removal")
                              .withStatus(HttpStatus.UNAUTHORIZED.value())
                              .build();
    }

    private static ApplicationProblem getNotLoggedIn() {
        return ProblemResponse.builder()
                              .withType(URI.create("user-not-logged-in"))
                              .withTitle("Unauthorized")
                              .withMessage("User is not logged in")
                              .withStatus(HttpStatus.UNAUTHORIZED.value())
                              .build();
    }

    private static ApplicationProblem getMissingHeader() {
        return ProblemResponse.builder()
                              .withType(URI.create("missing-header"))
                              .withTitle("Unauthorized")
                              .withMessage("Missing Authorization Bearer header")
                              .withStatus(HttpStatus.UNAUTHORIZED.value())
                              .build();
    }

    private static ApplicationProblem getMalformedToken() {
        return ProblemResponse.builder()
                              .withType(URI.create("malformed-token"))
                              .withTitle("Unauthorized")
                              .withMessage("Could not extract claims from JWT")
                              .withStatus(HttpStatus.UNAUTHORIZED.value())
                              .build();
    }

    private static ApplicationProblem getInvalidToken() {
        return ProblemResponse.builder()
                              .withType(URI.create("invalid-token"))
                              .withTitle("Unauthorized")
                              .withMessage("Token is invalid or has expired")
                              .withStatus(HttpStatus.UNAUTHORIZED.value())
                              .build();
    }

    private static ApplicationProblem getInvalidRole() {
        return ProblemResponse.builder()
                              .withType(URI.create("invalid-role"))
                              .withTitle("Forbidden")
                              .withMessage("User does not have designated role for this operation")
                              .withStatus(HttpStatus.FORBIDDEN.value())
                              .build();
    }
}
