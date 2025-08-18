package org.kiedygramy.backend.exception.handler;

import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.kiedygramy.backend.exception.ApplicationException;
import org.kiedygramy.backend.exception.domain.problem.Problem;
import org.kiedygramy.backend.exception.domain.problem.ProblemResponse;
import org.kiedygramy.backend.exception.handler.factory.ConstraintViolationLogMessageFactory;
import org.kiedygramy.backend.exception.handler.factory.HttpMessageNotReadableLogMessageFactory;
import org.kiedygramy.backend.exception.handler.factory.ValidationLogMessageFactory;
import org.kiedygramy.backend.exception.validation.ValidationErrorFactory;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.data.mapping.PropertyReferenceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.net.URI;
import java.util.Collections;

@Slf4j
@Order(Ordered.HIGHEST_PRECEDENCE)
@ControllerAdvice
public class RestExceptionHandler implements BaseExceptionHandler {

    @ExceptionHandler({BindException.class, MethodArgumentNotValidException.class})
    protected ResponseEntity<Problem> handleException(final BindException exception) {
        log.warn("{}", exception.getMessage(), exception);
        return createResponseEntity(HttpStatus.BAD_REQUEST, ValidationLogMessageFactory.create(exception),
                                    ValidationErrorFactory.create(exception.getAllErrors()));
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Problem> handleException(final ConstraintViolationException exception) {
        log.warn("{}", exception.getMessage(), exception);
        return createResponseEntity(HttpStatus.BAD_REQUEST, ConstraintViolationLogMessageFactory.create(exception),
                                    ValidationErrorFactory.create(exception));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Problem> handleException(final HttpMessageNotReadableException exception) {
        log.warn("{}", exception.getMessage(), exception);
        return createResponseEntity(HttpStatus.BAD_REQUEST, HttpMessageNotReadableLogMessageFactory.create(exception),
                                    Collections.emptyList());
    }

    @ExceptionHandler(PropertyReferenceException.class)
    public ResponseEntity<Problem> handleException(final PropertyReferenceException exception) {
        log.warn("{}", exception.getMessage(), exception);
        return createResponseEntity(HttpStatus.BAD_REQUEST,
                                    "Validation failed for key 'sort'",
                                    ValidationErrorFactory.create(exception));
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Problem> handleException(final HttpRequestMethodNotSupportedException exception) {
        log.warn("{}", exception.getMessage(), exception);
        return createResponseEntity(HttpStatus.METHOD_NOT_ALLOWED, exception.getMessage(), Collections.emptyList());
    }

    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<Problem> handleException(final HttpMediaTypeNotSupportedException exception) {
        log.warn("{}", exception.getMessage(), exception);
        return createResponseEntity(HttpStatus.BAD_REQUEST, exception.getMessage(), Collections.emptyList());
    }

    /*@ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<Problem> handleException(final BadCredentialsException exception) {
        log.warn("{}", exception.getMessage(), exception);
        return createResponseEntity(HttpStatus.BAD_REQUEST, exception.getMessage(), Collections.emptyList());
    }

    @ExceptionHandler(DisabledException.class)
    public ResponseEntity<Problem> handleException(final DisabledException exception) {
        log.warn("{}", exception.getMessage(), exception);
        return createResponseEntity(HttpStatus.UNAUTHORIZED, exception.getMessage(), Collections.emptyList());
    }*/

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Problem> handleException(final NoResourceFoundException exception) {
        log.warn("{}", exception.getMessage(), exception);
        return createResponseEntity(HttpStatus.NOT_FOUND, exception.getMessage(), Collections.emptyList());
    }

    @ExceptionHandler(ApplicationException.class)
    protected ResponseEntity<Problem> handleException(final ApplicationException exception) {
        log.warn("{}", exception.getMessage(), exception);
        final var problem = exception.getProblem();
        final var response = ProblemResponse.builder()
                                            .withTitle(problem.getTitle())
                                            .withMessage(exception.getMessage())
                                            .withStatus(problem.getStatus())
                                            .withType(URI.create(problem.getType()
                                                                        .toString()))
                                            .build();
        return createResponseEntity(response);
    }
}
