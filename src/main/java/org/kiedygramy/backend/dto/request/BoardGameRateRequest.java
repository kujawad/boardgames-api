package org.kiedygramy.backend.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.kiedygramy.backend.utils.constraints.ConstraintConstants;

@Getter
@AllArgsConstructor
public class BoardGameRateRequest {

    @NotNull
    @Min(ConstraintConstants.BoardGameRequest.RATING_MIN_LENGTH)
    @Max(ConstraintConstants.BoardGameRequest.RATING_MAX_LENGTH)
    private final int rating;
}
