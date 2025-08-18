package org.kiedygramy.backend.exception.domain.problem.game;

import org.kiedygramy.backend.exception.domain.problem.ApplicationProblem;
import org.kiedygramy.backend.exception.domain.problem.ProblemResponse;
import org.springframework.http.HttpStatus;

import java.net.URI;

public abstract class GameProblem {

    public static final ApplicationProblem GAME_NOT_FOUND = getGameNotFound();

    private static ApplicationProblem getGameNotFound() {
        return ProblemResponse.builder()
                              .withType(URI.create("game-not-found"))
                              .withTitle("Game not found")
                              .withMessage("Game with identifier {0} does not exists")
                              .withStatus(HttpStatus.NOT_FOUND.value())
                              .build();
    }
}
