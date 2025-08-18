package org.kiedygramy.backend.exception.service;

import lombok.ToString;
import org.kiedygramy.backend.exception.ApplicationException;
import org.kiedygramy.backend.exception.domain.problem.ApplicationProblem;

@ToString
public class ServiceException extends ApplicationException {

    public ServiceException(final ApplicationProblem problem, final Object... messageParameters) {
        super(problem, messageParameters);
    }
}
