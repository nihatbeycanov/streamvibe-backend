package com.streamvibe.service.impl;

import com.streamvibe.dto.response.*;
import com.streamvibe.entity.*;
import com.streamvibe.exception.BadRequestException;
import com.streamvibe.exception.ResourceNotFoundException;
import com.streamvibe.repository.*;
import com.streamvibe.service.ContentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ContentServiceImpl implements ContentService {

    private final ContentRepository contentRepository;
    private final ContentPersonRepository contentPersonRepository;
    private final SeasonRepository seasonRepository;
    private final EpisodeRepository episodeRepository;
    private final ReviewRepository reviewRepository;

    @Override
    public List<ContentSummaryResponse> getHero() {
        List<Content> heroContent = contentRepository.findByIsFeaturedTrue();
        return heroContent.stream()
                .map(this::toSummary)
                .collect(Collectors.toList());
    }

    @Override
    public List<ContentSummaryResponse> getContentByGenreType(String type) {
        if (type == null || type.isBlank()) {
            throw new BadRequestException("Query param 'type' is required");
        }

        List<Content> contentList = contentRepository.findByType(type);
        return contentList.stream()
                .map(this::toSummary)
                .collect(Collectors.toList());
    }

    @Override
    public List<ContentSummaryResponse> getTopTen(String type) {
        if (type == null || type.isBlank()) {
            throw new BadRequestException("Query param 'type' is required");
        }

        List<Content> contentList = contentRepository.findByTypeOrderByTopTenRankAsc(type);
        return contentList.stream()
                .map(this::toSummary)
                .collect(Collectors.toList());
    }

    @Override
    public List<ContentSummaryResponse> getContentList(String type, String filter, Integer limit) {
        List<Content> contentList;

        // decide which repository query to run based on the filter value
        if ("trending".equalsIgnoreCase(filter)) {
            contentList = contentRepository.findByTypeAndIsTrendingTrue(type);
        } else if ("new-release".equalsIgnoreCase(filter)) {
            contentList = contentRepository.findByTypeAndIsNewReleaseTrue(type);
        } else if ("must-watch".equalsIgnoreCase(filter)) {
            contentList = contentRepository.findByTypeAndIsMustWatchTrue(type);
        } else {
            contentList = contentRepository.findByType(type);
        }

        List<ContentSummaryResponse> responses = contentList.stream()
                .map(this::toSummary)
                .collect(Collectors.toList());

        // apply limit if provided
        if (limit != null && limit > 0 && responses.size() > limit) {
            return responses.subList(0, limit);
        }

        return responses;
    }

    @Override
    public ContentDetailResponse getContentDetail(String idParam) {
        Long id = parseId(idParam);
        Content content = contentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Content not found with id: " + id));

        List<GenreResponse> genres = content.getContentGenres().stream()
                .map(cg -> GenreResponse.builder()
                        .id(cg.getGenre().getId())
                        .name(cg.getGenre().getName())
                        .type(cg.getGenre().getType())
                        .build())
                .collect(Collectors.toList());

        List<String> languages = content.getContentLanguages().stream()
                .map(ContentLanguage::getLanguageName)
                .collect(Collectors.toList());

        List<ContentPerson> contentPeople = contentPersonRepository.findByContentId(content.getId());

        List<PersonRoleResponse> cast = new ArrayList<>();
        List<PersonRoleResponse> directors = new ArrayList<>();
        List<PersonRoleResponse> music = new ArrayList<>();

        for (ContentPerson cp : contentPeople) {
            PersonRoleResponse personResponse = PersonRoleResponse.builder()
                    .id(cp.getPerson().getId())
                    .name(cp.getPerson().getName())
                    .photoUrl(cp.getPerson().getPhotoUrl())
                    .role(cp.getRole())
                    .characterName(cp.getCharacterName())
                    .build();

            if ("ACTOR".equalsIgnoreCase(cp.getRole())) {
                cast.add(personResponse);
            } else if ("DIRECTOR".equalsIgnoreCase(cp.getRole())) {
                directors.add(personResponse);
            } else if ("MUSIC".equalsIgnoreCase(cp.getRole())) {
                music.add(personResponse);
            }
        }

        return ContentDetailResponse.builder()
                .id(content.getId())
                .title(content.getTitle())
                .description(content.getDescription())
                .type(content.getType())
                .releaseYear(content.getReleaseYear())
                .posterUrl(content.getPosterUrl())
                .bannerUrl(content.getBannerUrl())
                .trailerUrl(content.getTrailerUrl())
                .rating(content.getRating())
                .durationMinutes(content.getDurationMinutes())
                .genres(genres)
                .languages(languages)
                .cast(cast)
                .directors(directors)
                .music(music)
                .build();
    }

    @Override
    public List<SeasonResponse> getSeasons(String idParam) {
        Long id = parseId(idParam);

        // make sure the content actually exists before listing its seasons
        if (!contentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Content not found with id: " + id);
        }

        List<Season> seasons = seasonRepository.findByContentIdOrderBySeasonNumberAsc(id);

        List<SeasonResponse> seasonResponses = new ArrayList<>();
        for (Season season : seasons) {
            List<Episode> episodes = episodeRepository.findBySeasonIdOrderByEpisodeNumberAsc(season.getId());

            List<EpisodeResponse> episodeResponses = episodes.stream()
                    .map(episode -> EpisodeResponse.builder()
                            .id(episode.getId())
                            .episodeNumber(episode.getEpisodeNumber())
                            .title(episode.getTitle())
                            .durationMinutes(episode.getDurationMinutes())
                            .videoUrl(episode.getVideoUrl())
                            .build())
                    .collect(Collectors.toList());

            seasonResponses.add(SeasonResponse.builder()
                    .id(season.getId())
                    .seasonNumber(season.getSeasonNumber())
                    .title(season.getTitle())
                    .episodes(episodeResponses)
                    .build());
        }

        return seasonResponses;
    }

    @Override
    public List<ReviewResponse> getReviews(String idParam) {
        Long id = parseId(idParam);

        if (!contentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Content not found with id: " + id);
        }

        List<Review> reviews = reviewRepository.findByContentIdOrderByCreatedAtDesc(id);

        return reviews.stream()
                .map(review -> ReviewResponse.builder()
                        .id(review.getId())
                        .username(review.getUser().getUsername())
                        .rating(review.getRating())
                        .comment(review.getComment())
                        .createdAt(review.getCreatedAt())
                        .build())
                .collect(Collectors.toList());
    }

    // converts the raw string path variable into a Long, throwing 400 on bad format
    private Long parseId(String idParam) {
        try {
            return Long.parseLong(idParam);
        } catch (NumberFormatException e) {
            throw new BadRequestException("Invalid content id format: " + idParam);
        }
    }

    private ContentSummaryResponse toSummary(Content content) {
        List<GenreResponse> genres = content.getContentGenres().stream()
                .map(cg -> GenreResponse.builder()
                        .id(cg.getGenre().getId())
                        .name(cg.getGenre().getName())
                        .type(cg.getGenre().getType())
                        .build())
                .collect(Collectors.toList());

        return ContentSummaryResponse.builder()
                .id(content.getId())
                .title(content.getTitle())
                .type(content.getType())
                .releaseYear(content.getReleaseYear())
                .posterUrl(content.getPosterUrl())
                .bannerUrl(content.getBannerUrl())
                .rating(content.getRating())
                .topTenRank(content.getTopTenRank())
                .genres(genres)
                .build();
    }
}
