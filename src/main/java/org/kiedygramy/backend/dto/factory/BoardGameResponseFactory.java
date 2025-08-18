package org.kiedygramy.backend.dto.factory;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.kiedygramy.backend.dto.response.BoardGameResponse;
import org.kiedygramy.backend.model.boardgame.BoardGame;
import org.springframework.data.domain.Page;
import org.springframework.data.web.PagedModel;

import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class BoardGameResponseFactory extends AbstractResponseFactory<BoardGameResponse, BoardGame> {

    private static final BoardGameResponseFactory INSTANCE = new BoardGameResponseFactory();

    public static BoardGameResponse create(final BoardGame boardGame) {
        return INSTANCE.map(boardGame);
    }

    public static PagedModel<BoardGameResponse> create(final Page<BoardGame> boardGame) {
        return INSTANCE.map(boardGame);
    }

    public static List<BoardGameResponse> create(final List<BoardGame> boardGames) {
        return INSTANCE.map(boardGames);
    }

    @Override
    BoardGameResponse map(final BoardGame boardGame) {
        return BoardGameResponse.builder()
                                .withName(boardGame.getName())
                                .withPublicId(boardGame.getPublicId())
                                .withRating(boardGame.getRating())
                                .withBggAverage(boardGame.getBggAverage())
                                .withBggId(boardGame.getBggId())
                                .withBggRank(boardGame.getBggRank())
                                .withIsExpansion(boardGame.getIsExpansion())
                                .withYearPublished(boardGame.getYearPublished())
                                .build();
    }
}
