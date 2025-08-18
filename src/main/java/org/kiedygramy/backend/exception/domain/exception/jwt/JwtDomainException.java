package org.kiedygramy.backend.exception.domain.exception.jwt;

import org.kiedygramy.backend.exception.ApplicationException;
import org.kiedygramy.backend.exception.domain.problem.ApplicationProblem;

public class JwtDomainException extends ApplicationException {
    public JwtDomainException(final ApplicationProblem problem, final Object... messageParameters) {
        super(problem, messageParameters);
    }
}
