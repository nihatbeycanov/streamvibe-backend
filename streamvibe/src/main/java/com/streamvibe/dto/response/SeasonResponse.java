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
public class SeasonResponse {
    private Long id;
    private Integer seasonNumber;
    private String title;
    private List<EpisodeResponse> episodes;
}
