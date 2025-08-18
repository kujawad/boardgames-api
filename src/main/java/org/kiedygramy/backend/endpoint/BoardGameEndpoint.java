package org.kiedygramy.backend.endpoint;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.kiedygramy.backend.dto.request.BoardGameRateRequest;
import org.kiedygramy.backend.dto.request.BoardGameRequest;
import org.kiedygramy.backend.dto.response.BoardGameResponse;
import org.kiedygramy.backend.dto.factory.BoardGameResponseFactory;
import org.kiedygramy.backend.service.BoardGameService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = {"/boardgames"})
@AllArgsConstructor
public class BoardGameEndpoint {

    private final BoardGameService service;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    public PagedModel<BoardGameResponse> getAllBoardGames(@PageableDefault final Pageable pageable) {
        return BoardGameResponseFactory.create(service.getAll(pageable));
    }

    @GetMapping(path = "/{publicId}", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    public BoardGameResponse getAllBoardGames(@PathVariable final String publicId) {
        return BoardGameResponseFactory.create(service.getByPublicId(publicId));
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(value = HttpStatus.CREATED)
    public void addBoardGame(@Valid @RequestBody final BoardGameRequest request) {
        service.add(request);
    }

    @PatchMapping(path = {"/{publicId}/rate"})
    @ResponseStatus(value = HttpStatus.NO_CONTENT)
    public void rateBoardGame(@PathVariable final String publicId,
                              @Valid @RequestBody final BoardGameRateRequest request) {
        service.rate(publicId, request);
    }
}
