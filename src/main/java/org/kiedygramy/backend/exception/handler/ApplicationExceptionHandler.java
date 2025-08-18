package org.kiedygramy.backend.exception.handler;

import lombok.extern.slf4j.Slf4j;
import org.kiedygramy.backend.exception.domain.problem.Problem;
import org.kiedygramy.backend.exception.domain.problem.ProblemResponse;
import org.kiedygramy.backend.exception.service.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.net.URI;

@Slf4j
@ControllerAdvice
public class ApplicationExceptionHandler implements BaseExceptionHandler {

    @ExceptionHandler(Throwable.class)
    public ResponseEntity<Problem> handleException(final Throwable throwable) {
        log.warn("Unexpected server exception: {}", throwable.getMessage(), throwable);
        return createResponseEntity(HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(ServiceException.class)
    public ResponseEntity<Problem> handleException(final ServiceException serviceException) {
        log.warn("Unexpected server exception: {}", serviceException.getMessage(), serviceException);
        final var problem = serviceException.getProblem();
        final var response = ProblemResponse.builder()
                                            .withTitle(problem.getTitle())
                                            .withMessage(serviceException.getMessage())
                                            .withStatus(problem.getStatus())
                                            .withType(URI.create(problem.getType()
                                                                        .toString()))
                                            .build();
        return createResponseEntity(response);
    }
}
