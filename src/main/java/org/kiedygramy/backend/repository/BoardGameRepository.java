package org.kiedygramy.backend.repository;

import org.kiedygramy.backend.model.boardgame.BoardGame;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface BoardGameRepository extends JpaRepository<BoardGame, UUID> {
    Optional<BoardGame> findByPublicId(final String publicId);
    Page<BoardGame> findBoardGamesByNameStartingWithIgnoreCase(final String name, final Pageable pageable);
}
