package org.kiedygramy.backend.exception.domain.problem.role;

import org.kiedygramy.backend.exception.domain.problem.ApplicationProblem;
import org.kiedygramy.backend.exception.domain.problem.ProblemResponse;
import org.springframework.http.HttpStatus;

import java.net.URI;

public abstract class RoleProblem {

    public static final ApplicationProblem ROLE_NOT_FOUND = getRoleNotFound();
    public static final ApplicationProblem ROLE_ALREADY_EXISTS = getRoleAlreadyExists();

    private static ApplicationProblem getRoleNotFound() {
        return ProblemResponse.builder()
                              .withType(URI.create("role-not-found"))
                              .withTitle("Role not found")
                              .withMessage("Role with type {0} not found")
                              .withStatus(HttpStatus.NOT_FOUND.value())
                              .build();
    }

    private static ApplicationProblem getRoleAlreadyExists() {
        return ProblemResponse.builder()
                              .withType(URI.create("role-already-exists"))
                              .withTitle("Role already exists")
                              .withMessage("Role with identifier {0} already exists")
                              .withStatus(HttpStatus.CONFLICT.value())
                              .build();
    }
}
