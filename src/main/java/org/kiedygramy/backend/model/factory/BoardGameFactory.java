package org.kiedygramy.backend.model.factory;

import org.kiedygramy.backend.dto.request.BoardGameRequest;
import org.kiedygramy.backend.model.boardgame.BoardGame;

public final class BoardGameFactory {

    public static BoardGame create(final BoardGameRequest request) {
        return new BoardGame.Builder().withName(request.getName())
                                      .withRating(request.getRating())
                                      .build();
    }
}
