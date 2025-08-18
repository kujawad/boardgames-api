package org.kiedygramy.backend.service;

import lombok.AllArgsConstructor;
import org.kiedygramy.backend.dto.request.BoardGameRateRequest;
import org.kiedygramy.backend.dto.request.BoardGameRequest;
import org.kiedygramy.backend.exception.domain.exception.boardgame.BoardGameNotFoundException;
import org.kiedygramy.backend.model.boardgame.BoardGame;
import org.kiedygramy.backend.model.factory.BoardGameFactory;
import org.kiedygramy.backend.repository.BoardGameRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class BoardGameService {

    private final BoardGameRepository repository;

    @Transactional
    public void add(final BoardGameRequest request) {
        repository.save(BoardGameFactory.create(request));
    }

    @Transactional
    public void rate(final String publicId, final BoardGameRateRequest request) {
        final BoardGame boardGame = repository.findByPublicId(publicId)
                                              .orElseThrow(() -> new RuntimeException("BoardGameDoesNotExists"));
        boardGame.rate(request.getRating());
        repository.save(boardGame);
    }

    public Page<BoardGame> getAll(final Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Page<BoardGame> getAllByName(final String name, final Pageable pageable) {
        return repository.findBoardGamesByNameStartingWithIgnoreCase(name, pageable);
    }

    public BoardGame getByPublicId(final String publicId) {
        return repository.findByPublicId(publicId)
                         .orElseThrow(() -> new BoardGameNotFoundException(publicId));
    }
}
