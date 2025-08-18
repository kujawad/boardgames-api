package org.kiedygramy.backend.endpoint.search;

import lombok.AllArgsConstructor;
import org.kiedygramy.backend.dto.factory.BoardGameResponseFactory;
import org.kiedygramy.backend.dto.response.BoardGameResponse;
import org.kiedygramy.backend.service.BoardGameService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = {"/search"})
@AllArgsConstructor
public class SearchEndpoint {

    private final BoardGameService service;

    @GetMapping(path = "/boardgame", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    public PagedModel<BoardGameResponse> searchBy(@RequestParam(name = "q") final String name, @PageableDefault final Pageable pageable) {
        return BoardGameResponseFactory.create(service.getAllByName(name, pageable));
    }
}
