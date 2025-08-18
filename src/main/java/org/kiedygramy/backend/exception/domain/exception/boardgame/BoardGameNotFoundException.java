package org.kiedygramy.backend.exception.domain.exception.boardgame;

import lombok.ToString;
import org.kiedygramy.backend.exception.ApplicationException;
import org.kiedygramy.backend.exception.domain.problem.rankmaster.BoardGameProblem;

@ToString
public class BoardGameNotFoundException extends ApplicationException {

    public BoardGameNotFoundException(final Object... messageParameters) {
        super(BoardGameProblem.BOARD_GAME_NOT_FOUND, messageParameters);
    }
}
