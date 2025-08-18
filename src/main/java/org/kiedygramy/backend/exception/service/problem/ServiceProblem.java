package org.kiedygramy.backend.exception.service.problem;

import org.kiedygramy.backend.exception.domain.problem.ApplicationProblem;
import org.kiedygramy.backend.exception.domain.problem.ProblemResponse;
import org.springframework.http.HttpStatus;

import java.net.URI;

public abstract class ServiceProblem {

    public static final ApplicationProblem SERVICE_SERVLET_PROBLEM = getServiceServletProblem();
    public static final ApplicationProblem SERVICE_IO_PROBLEM = getServiceIoProblem();

    private static ApplicationProblem getServiceServletProblem() {
        return ProblemResponse.builder()
                              .withType(URI.create("service-servlet-problem"))
                              .withTitle("Service encountered unexpected error")
                              .withMessage("Service encountered servlet exception")
                              .withStatus(HttpStatus.INTERNAL_SERVER_ERROR.value())
                              .build();
    }

    private static ApplicationProblem getServiceIoProblem() {
        return ProblemResponse.builder()
                              .withType(URI.create("service-io-problem"))
                              .withTitle("Service encountered unexpected error")
                              .withMessage("Service encountered IO exception")
                              .withStatus(HttpStatus.INTERNAL_SERVER_ERROR.value())
                              .build();
    }
}
