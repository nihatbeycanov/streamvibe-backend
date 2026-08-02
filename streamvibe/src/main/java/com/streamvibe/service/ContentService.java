package com.streamvibe.service;

import com.streamvibe.dto.response.ContentDetailResponse;
import com.streamvibe.dto.response.ContentSummaryResponse;
import com.streamvibe.dto.response.ReviewResponse;
import com.streamvibe.dto.response.SeasonResponse;

import java.util.List;

public interface ContentService {

    List<ContentSummaryResponse> getHero();

    List<ContentSummaryResponse> getContentByGenreType(String type);

    List<ContentSummaryResponse> getTopTen(String type);

    List<ContentSummaryResponse> getContentList(String type, String filter, Integer limit);

    ContentDetailResponse getContentDetail(String idParam);

    List<SeasonResponse> getSeasons(String idParam);

    List<ReviewResponse> getReviews(String idParam);
}
