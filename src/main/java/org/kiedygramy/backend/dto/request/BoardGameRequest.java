package org.kiedygramy.backend.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.Range;
import org.kiedygramy.backend.utils.constraints.ConstraintConstants;

@Getter
@AllArgsConstructor
public class BoardGameRequest {

    @NotNull
    @NotEmpty
    @Length(max = ConstraintConstants.BoardGameRequest.NAME_MAX_LENGTH)
    private final String name;


    @Range(min = ConstraintConstants.BoardGameRequest.RATING_MIN_LENGTH,
           max = ConstraintConstants.BoardGameRequest.RATING_MAX_LENGTH)
    private final int rating;
}
