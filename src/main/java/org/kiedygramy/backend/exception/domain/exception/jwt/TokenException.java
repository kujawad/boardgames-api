package org.kiedygramy.backend.exception.domain.exception.jwt;

import lombok.ToString;
import org.kiedygramy.backend.exception.ApplicationException;
import org.kiedygramy.backend.exception.domain.problem.ApplicationProblem;

@ToString
public class TokenException extends ApplicationException {
    public TokenException(final ApplicationProblem problem, final Object... messageParameters) {
        super(problem, messageParameters);
    }
}
