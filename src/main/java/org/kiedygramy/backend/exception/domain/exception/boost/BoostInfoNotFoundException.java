package org.kiedygramy.backend.exception.domain.exception.boost;

import lombok.ToString;
import org.kiedygramy.backend.exception.ApplicationException;
import org.kiedygramy.backend.exception.domain.problem.boost.BoostProblem;

@ToString
public class BoostInfoNotFoundException extends ApplicationException {
    public BoostInfoNotFoundException(final Object... messageParameters) {
        super(BoostProblem.BOOST_INFO_NOT_FOUND, messageParameters);
    }
}
