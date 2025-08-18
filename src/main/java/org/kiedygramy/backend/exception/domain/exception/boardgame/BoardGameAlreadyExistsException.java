package org.kiedygramy.backend.exception.domain.exception.boardgame;

import lombok.ToString;
import org.kiedygramy.backend.exception.ApplicationException;
import org.kiedygramy.backend.exception.domain.problem.rankmaster.BoardGameProblem;

@ToString
public class BoardGameAlreadyExistsException extends ApplicationException {

    public BoardGameAlreadyExistsException(final Object... messageParameters) {
        super(BoardGameProblem.BOARD_GAME_ALREADY_EXISTS, messageParameters);
    }
}
