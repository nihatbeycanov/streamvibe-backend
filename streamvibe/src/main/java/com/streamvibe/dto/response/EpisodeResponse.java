package com.streamvibe.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EpisodeResponse {
    private Long id;
    private Integer episodeNumber;
    private String title;
    private Integer durationMinutes;
    private String videoUrl;
}
