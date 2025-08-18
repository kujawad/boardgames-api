package org.kiedygramy.backend.model.boardgame;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.*;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.kiedygramy.backend.model.auditable.AuditableEntity;
import org.kiedygramy.backend.utils.constraints.ConstraintConstants;

@Getter
@Builder(setterPrefix = "with")
@Entity
@Table(name = "boardgames")
@AllArgsConstructor(access = AccessLevel.PACKAGE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class BoardGame extends AuditableEntity {

    @Column(name = "public_id", length = ConstraintConstants.BoardGame.PUBLIC_ID_MAX_LENGTH,
            columnDefinition = "VARCHAR(" + ConstraintConstants.BoardGame.PUBLIC_ID_MAX_LENGTH +
                               ")  DEFAULT generate_boardgame_public_id()")
    private String publicId;

    @Column(name = "name", nullable = false, length = ConstraintConstants.BoardGame.NAME_MAX_LENGTH)
    private String name;

    @Column(name = "year_published", nullable = false)
    private Integer yearPublished;

    @Column(name = "bgg_id", nullable = false)
    private Long bggId;

    @Column(name = "bgg_rank", nullable = false)
    private Integer bggRank;

    @Column(name = "bgg_average")
    private Double bggAverage;

    @Column(name = "is_expansion", nullable = false)
    @Builder.Default
    private Boolean isExpansion = false;

    @Column(name = "rating")
    @Min(ConstraintConstants.BoardGame.RATING_MIN_LENGTH)
    @Max(ConstraintConstants.BoardGame.RATING_MAX_LENGTH)
    private Integer rating;

    @Override
    protected void prePersist() {
        publicId = BoardGamePublicIdGenerator.generate();
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof final BoardGame boardGame)) {
            return false;
        }

        return new EqualsBuilder().append(publicId, boardGame.publicId)
                                  .append(name, boardGame.name)
                                  .append(yearPublished, boardGame.yearPublished)
                                  .append(bggId, boardGame.bggId)
                                  .append(bggRank, boardGame.bggRank)
                                  .append(bggAverage, boardGame.bggAverage)
                                  .append(isExpansion, boardGame.isExpansion)
                                  .append(rating, boardGame.rating)
                                  .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(publicId)
                                          .append(name)
                                          .append(yearPublished)
                                          .append(bggId)
                                          .append(bggRank)
                                          .append(bggAverage)
                                          .append(isExpansion)
                                          .append(rating)
                                          .toHashCode();
    }

    public void rate(final int rating) {
        this.rating = rating;
    }
}
