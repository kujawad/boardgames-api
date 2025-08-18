package org.kiedygramy.backend.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.kiedygramy.backend.dto.BaseResponse;

@Getter
@RequiredArgsConstructor
@Builder(setterPrefix = "with")
public class BoardGameResponse extends BaseResponse {
    private final String name;
    private final Integer rating;
    private final String publicId;
    private final Integer yearPublished;
    private final Long bggId;
    private final Integer bggRank;
    private final Double bggAverage;
    private final Boolean isExpansion;
}

