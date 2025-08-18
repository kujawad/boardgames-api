package org.kiedygramy.backend.exception.domain.exception.auth;

import lombok.ToString;
import org.kiedygramy.backend.exception.ApplicationException;
import org.kiedygramy.backend.exception.domain.problem.ApplicationProblem;

@ToString
public class AuthException extends ApplicationException {
    public AuthException(final ApplicationProblem problem, final Object... messageParameters) {
        super(problem, messageParameters);
    }
}
