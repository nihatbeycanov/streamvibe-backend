package com.streamvibe.service.impl;

import com.streamvibe.dto.response.GenreResponse;
import com.streamvibe.entity.Genre;
import com.streamvibe.repository.GenreRepository;
import com.streamvibe.service.GenreService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GenreServiceImpl implements GenreService {

    private final GenreRepository genreRepository;

    @Override
    public List<GenreResponse> getGenres(String type) {
        List<Genre> genres;

        // default type is "all", meaning no filtering
        if (type == null || type.equalsIgnoreCase("all")) {
            genres = genreRepository.findAll();
        } else {
            genres = genreRepository.findByType(type);
        }

        return genres.stream()
                .map(genre -> GenreResponse.builder()
                        .id(genre.getId())
                        .name(genre.getName())
                        .type(genre.getType())
                        .build())
                .collect(Collectors.toList());
    }
}
