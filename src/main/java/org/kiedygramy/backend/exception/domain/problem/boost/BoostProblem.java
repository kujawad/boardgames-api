package org.kiedygramy.backend.exception.domain.problem.boost;

import org.kiedygramy.backend.exception.domain.problem.ApplicationProblem;
import org.kiedygramy.backend.exception.domain.problem.ProblemResponse;
import org.springframework.http.HttpStatus;

import java.net.URI;

public abstract class BoostProblem {

    public static final ApplicationProblem BOOST_INFO_STATUS_INVALID = getBoostInfoStatusInvalid();
    public static final ApplicationProblem BOOST_INFO_NOT_FOUND = getBoostInfoNotFound();
    public static final ApplicationProblem SELF_BOOST_CONFLICT = getSelfBoostConflict();
    public static final ApplicationProblem GAME_ALREADY_BOOSTED_BY_BOOSTER = getGameAlreadyBoostedByBooster();

    private static ApplicationProblem getBoostInfoStatusInvalid() {
        return ProblemResponse.builder()
                              .withType(URI.create("invalid-boost-info-status"))
                              .withTitle("Bad request")
                              .withMessage("Invalid boost info status: {0}")
                              .withStatus(HttpStatus.BAD_REQUEST.value())
                              .build();
    }

    private static ApplicationProblem getSelfBoostConflict() {
        return ProblemResponse.builder()
                              .withType(URI.create("self-boost-conflict"))
                              .withTitle("Self boost conflict")
                              .withMessage("You can't boost yourself")
                              .withStatus(HttpStatus.BAD_REQUEST.value())
                              .build();
    }

    private static ApplicationProblem getGameAlreadyBoostedByBooster() {
        return ProblemResponse.builder()
                              .withType(URI.create("game-already-boosted-by-booster"))
                              .withTitle("Game already boosted by booster")
                              .withMessage("You can't request boost for the same game from the same booster")
                              .withStatus(HttpStatus.BAD_REQUEST.value())
                              .build();
    }

    private static ApplicationProblem getBoostInfoNotFound() {
        return ProblemResponse.builder()
                              .withType(URI.create("boost-info-not-found"))
                              .withTitle("Boost info not found")
                              .withMessage("Boost info with identifier {0} not found")
                              .withStatus(HttpStatus.NOT_FOUND.value())
                              .build();
    }
}
