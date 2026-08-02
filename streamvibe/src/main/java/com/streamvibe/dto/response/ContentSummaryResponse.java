package com.streamvibe.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

// lightweight card used in listing endpoints (hero, top-ten, filters, genre listing)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ContentSummaryResponse {
    private Long id;
    private String title;
    private String type;
    private Integer releaseYear;
    private String posterUrl;
    private String bannerUrl;
    private Double rating;
    private Integer topTenRank;
    private List<GenreResponse> genres;
}
