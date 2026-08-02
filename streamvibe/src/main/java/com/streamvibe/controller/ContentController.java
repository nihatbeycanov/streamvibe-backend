package com.streamvibe.controller;

import com.streamvibe.dto.ApiResponse;
import com.streamvibe.dto.response.ContentDetailResponse;
import com.streamvibe.dto.response.ContentSummaryResponse;
import com.streamvibe.dto.response.ReviewResponse;
import com.streamvibe.dto.response.SeasonResponse;
import com.streamvibe.service.ContentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/content")
@RequiredArgsConstructor
public class ContentController {

    private final ContentService contentService;

    // NOTE: these static-path endpoints (hero, genres, top-ten) are declared
    // BEFORE the "/{id}" endpoint below so Spring does not try to match
    // "hero" or "top-ten" as a path variable value.

    @GetMapping("/hero")
    public ApiResponse<List<ContentSummaryResponse>> getHero() {
        return ApiResponse.success(contentService.getHero());
    }

    @GetMapping("/genres")
    public ApiResponse<List<ContentSummaryResponse>> getContentByGenreType(
            @RequestParam(name = "type") String type) {
        return ApiResponse.success(contentService.getContentByGenreType(type));
    }

    @GetMapping("/top-ten")
    public ApiResponse<List<ContentSummaryResponse>> getTopTen(
            @RequestParam(name = "type") String type) {
        return ApiResponse.success(contentService.getTopTen(type));
    }

    @GetMapping
    public ApiResponse<List<ContentSummaryResponse>> getContentList(
            @RequestParam(name = "type", required = false) String type,
            @RequestParam(name = "filter", required = false) String filter,
            @RequestParam(name = "limit", required = false, defaultValue = "10") Integer limit) {
        return ApiResponse.success(contentService.getContentList(type, filter, limit));
    }

    @GetMapping("/{id}")
    public ApiResponse<ContentDetailResponse> getContentDetail(@PathVariable String id) {
        return ApiResponse.success(contentService.getContentDetail(id));
    }

    @GetMapping("/{id}/seasons")
    public ApiResponse<List<SeasonResponse>> getSeasons(@PathVariable String id) {
        return ApiResponse.success(contentService.getSeasons(id));
    }

    @GetMapping("/{id}/reviews")
    public ApiResponse<List<ReviewResponse>> getReviews(@PathVariable String id) {
        return ApiResponse.success(contentService.getReviews(id));
    }
}
