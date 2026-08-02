package com.streamvibe.service;

import com.streamvibe.dto.response.FaqResponse;

import java.util.List;

public interface FaqService {

    List<FaqResponse> getFaqs();
}
