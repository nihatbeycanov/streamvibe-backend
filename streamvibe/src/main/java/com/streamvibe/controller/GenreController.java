package com.streamvibe.controller;

import com.streamvibe.dto.ApiResponse;
import com.streamvibe.dto.response.GenreResponse;
import com.streamvibe.service.GenreService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/genres")
@RequiredArgsConstructor
public class GenreController {

    private final GenreService genreService;

    @GetMapping
    public ApiResponse<List<GenreResponse>> getGenres(
            @RequestParam(name = "type", required = false, defaultValue = "all") String type) {
        List<GenreResponse> genres = genreService.getGenres(type);
        return ApiResponse.success(genres);
    }
}
