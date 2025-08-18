package org.kiedygramy.backend.exception.domain.exception.role;

import lombok.ToString;
import org.kiedygramy.backend.exception.ApplicationException;
import org.kiedygramy.backend.exception.domain.problem.role.RoleProblem;

@ToString
public class RoleNotFoundException extends ApplicationException {

    public RoleNotFoundException(final Object... messageParameters) {
        super(RoleProblem.ROLE_NOT_FOUND, messageParameters);
    }
}
