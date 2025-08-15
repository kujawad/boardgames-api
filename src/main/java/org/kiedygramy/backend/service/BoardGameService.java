package org.kiedygramy.backend.service;

import lombok.AllArgsConstructor;
import org.kiedygramy.backend.dto.request.BoardGameRateRequest;
import org.kiedygramy.backend.dto.request.BoardGameRequest;
import org.kiedygramy.backend.model.boardgame.BoardGame;
import org.kiedygramy.backend.model.factory.BoardGameFactory;
import org.kiedygramy.backend.repository.BoardGameRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class BoardGameService {

    private final BoardGameRepository repository;

    @Transactional
    public void addBoardGame(final BoardGameRequest request) {
        repository.save(BoardGameFactory.create(request));
    }

    @Transactional
    public void rateBoardGame(final String publicId, final BoardGameRateRequest request) {
        final BoardGame boardGame = repository.findByPublicId(publicId)
                                              .orElseThrow(() -> new RuntimeException("BoardGameDoesNotExists"));
        boardGame.rate(request.getRating());
        repository.save(boardGame);
    }

    public List<BoardGame> getAllBoardGames() {
        return repository.findAll();
    }
}
