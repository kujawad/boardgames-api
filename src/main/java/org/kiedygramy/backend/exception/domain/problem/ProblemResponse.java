package org.kiedygramy.backend.exception.domain.problem;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.*;
import org.kiedygramy.backend.exception.validation.ValidationError;
import org.springframework.http.HttpStatus;

import java.net.URI;
import java.util.List;
import java.util.Map;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@JsonNaming(PropertyNamingStrategies.KebabCaseStrategy.class)
@Builder(setterPrefix = "with")
public class ProblemResponse implements ApplicationProblem {

    private URI type;
    private Integer status;
    private String title;
    private String message;
    private Map<String, Object> extensions;
    private List<ValidationError> validationErrors;

    public ProblemResponse(final HttpStatus httpStatus) {
        this.status = httpStatus.value();
    }

    @Override
    @JsonIgnore
    public HttpStatus getHttpStatus() {
        return HttpStatus.resolve(this.status);
    }
}
