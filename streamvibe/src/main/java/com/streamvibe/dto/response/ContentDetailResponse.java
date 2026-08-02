package com.streamvibe.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ContentDetailResponse {
    private Long id;
    private String title;
    private String description;
    private String type;
    private Integer releaseYear;
    private String posterUrl;
    private String bannerUrl;
    private String trailerUrl;
    private Double rating;
    private Integer durationMinutes;
    private List<GenreResponse> genres;
    private List<String> languages;
    private List<PersonRoleResponse> cast;
    private List<PersonRoleResponse> directors;
    private List<PersonRoleResponse> music;
}
