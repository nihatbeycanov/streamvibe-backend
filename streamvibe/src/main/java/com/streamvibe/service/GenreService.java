package com.streamvibe.service;

import com.streamvibe.dto.response.GenreResponse;

import java.util.List;

public interface GenreService {

    List<GenreResponse> getGenres(String type);
}
