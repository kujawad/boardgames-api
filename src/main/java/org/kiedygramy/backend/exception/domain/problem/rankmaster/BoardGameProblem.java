package org.kiedygramy.backend.exception.domain.problem.rankmaster;

import org.kiedygramy.backend.exception.domain.problem.ApplicationProblem;
import org.kiedygramy.backend.exception.domain.problem.ProblemResponse;
import org.springframework.http.HttpStatus;

import java.net.URI;

public abstract class BoardGameProblem {

    public static final ApplicationProblem BOARD_GAME_NOT_FOUND = getBoardGameNotFound();
    public static final ApplicationProblem BOARD_GAME_ALREADY_EXISTS = getBoardGameAlreadyExists();

    private static ApplicationProblem getBoardGameNotFound() {
        return ProblemResponse.builder()
                              .withType(URI.create("boardgame-not-found"))
                              .withTitle("Board game not found")
                              .withMessage("Board game with identifier {0} does not exists")
                              .withStatus(HttpStatus.NOT_FOUND.value())
                              .build();
    }

    private static ApplicationProblem getBoardGameAlreadyExists() {
        return ProblemResponse.builder()
                              .withType(URI.create("boardgame-already-exists"))
                              .withTitle("Board game already exists")
                              .withMessage("Board game with identifier {0} already exists")
                              .withStatus(HttpStatus.CONFLICT.value())
                              .build();
    }
}
