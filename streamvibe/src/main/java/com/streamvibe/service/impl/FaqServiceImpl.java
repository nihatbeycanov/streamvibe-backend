package com.streamvibe.service.impl;

import com.streamvibe.dto.response.FaqResponse;
import com.streamvibe.repository.FaqRepository;
import com.streamvibe.service.FaqService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FaqServiceImpl implements FaqService {

    private final FaqRepository faqRepository;

    @Override
    public List<FaqResponse> getFaqs() {
        return faqRepository.findAllByOrderByOrderNumberAsc().stream()
                .map(faq -> FaqResponse.builder()
                        .id(faq.getId())
                        .question(faq.getQuestion())
                        .answer(faq.getAnswer())
                        .orderNumber(faq.getOrderNumber())
                        .build())
                .collect(Collectors.toList());
    }
}
