package org.kiedygramy.backend.exception.handler;

import org.kiedygramy.backend.exception.domain.problem.Problem;
import org.kiedygramy.backend.exception.domain.problem.ProblemResponse;
import org.kiedygramy.backend.exception.validation.ValidationError;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.net.URI;
import java.util.Collections;
import java.util.List;

interface BaseExceptionHandler {
    default ResponseEntity<Problem> createResponseEntity(final HttpStatus httpStatus) {
        return createResponseEntity(new ProblemResponse(httpStatus));
    }

    default ResponseEntity<Problem> createResponseEntity(final ProblemResponse problemResponse) {
        return createResponseEntity(problemResponse, problemResponse.getStatus());

    }

    default ResponseEntity<Problem> createResponseEntity(final ProblemResponse problem, final Integer httpStatus) {
        return ResponseEntity.status(httpStatus)
                             .contentType(MediaType.APPLICATION_JSON)
                             .body(problem);
    }

    default ResponseEntity<Problem> createResponseEntity(final HttpStatus httpStatus, final String message,
                                                         final ValidationError validationError) {
        return createResponseEntity(httpStatus, message, Collections.singletonList(validationError));
    }

    default ResponseEntity<Problem> createResponseEntity(final HttpStatus httpStatus, final String message,
                                                         final List<ValidationError> validationErrors) {
        return createResponseEntity(ProblemResponse.builder()
                                                   .withType(URI.create("common:validation-error"))
                                                   .withTitle("Request parameters are not valid")
                                                   .withStatus(httpStatus.value())
                                                   .withValidationErrors(validationErrors)
                                                   .withMessage(message)
                                                   .build());
    }


}
