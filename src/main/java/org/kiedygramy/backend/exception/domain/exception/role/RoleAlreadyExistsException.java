package org.kiedygramy.backend.exception.domain.exception.role;

import lombok.ToString;
import org.kiedygramy.backend.exception.ApplicationException;
import org.kiedygramy.backend.exception.domain.problem.ApplicationProblem;

@ToString
public class RoleAlreadyExistsException extends ApplicationException {

    public RoleAlreadyExistsException(final ApplicationProblem problem, final Object... messageParameters) {
        super(problem, messageParameters);
    }
}
