package org.kiedygramy.backend.exception.domain.exception.game;

import lombok.ToString;
import org.kiedygramy.backend.exception.ApplicationException;
import org.kiedygramy.backend.exception.domain.problem.game.GameProblem;

@ToString
public class GameNotFoundException extends ApplicationException {

    public GameNotFoundException(final Object... messageParameters) {
        super(GameProblem.GAME_NOT_FOUND, messageParameters);
    }
}
