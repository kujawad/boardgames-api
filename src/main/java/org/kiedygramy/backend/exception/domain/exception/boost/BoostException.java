package org.kiedygramy.backend.exception.domain.exception.boost;

import lombok.ToString;
import org.kiedygramy.backend.exception.ApplicationException;
import org.kiedygramy.backend.exception.domain.problem.ApplicationProblem;

@ToString
public class BoostException extends ApplicationException {
    public BoostException(final ApplicationProblem problem, final Object... messageParameters) {
        super(problem, messageParameters);
    }
}
