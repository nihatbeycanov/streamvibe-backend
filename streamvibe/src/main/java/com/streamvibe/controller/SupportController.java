package com.streamvibe.controller;

import com.streamvibe.dto.ApiResponse;
import com.streamvibe.dto.request.ContactRequest;
import com.streamvibe.dto.response.ContactMessageResponse;
import com.streamvibe.service.SupportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/support")
@RequiredArgsConstructor
public class SupportController {

    private final SupportService supportService;

    @PostMapping("/contact")
    public ApiResponse<ContactMessageResponse> contact(@Valid @RequestBody ContactRequest request) {
        ContactMessageResponse response = supportService.submitContactMessage(request);
        return ApiResponse.success(response, "Your message has been submitted");
    }
}
