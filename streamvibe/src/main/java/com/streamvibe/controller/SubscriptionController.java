package com.streamvibe.controller;

import com.streamvibe.dto.ApiResponse;
import com.streamvibe.dto.request.SubscribeRequest;
import com.streamvibe.dto.response.PricingPlanResponse;
import com.streamvibe.dto.response.SubscriptionResponse;
import com.streamvibe.security.UserPrincipal;
import com.streamvibe.service.PricingPlanService;
import com.streamvibe.service.SubscriptionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;
    private final PricingPlanService pricingPlanService;

    @GetMapping("/plans")
    public ApiResponse<List<PricingPlanResponse>> getPlans(
            @RequestParam(name = "billing", required = false, defaultValue = "monthly") String billing) {
        return ApiResponse.success(pricingPlanService.getPlans(billing));
    }

    @PostMapping("/subscribe")
    public ApiResponse<SubscriptionResponse> subscribe(
            @AuthenticationPrincipal UserPrincipal principal,
            @Valid @RequestBody SubscribeRequest request) {
        SubscriptionResponse response = subscriptionService.subscribe(principal.getId(), request);
        return ApiResponse.success(response, "Subscribed successfully");
    }

    @GetMapping("/my")
    public ApiResponse<SubscriptionResponse> mySubscription(@AuthenticationPrincipal UserPrincipal principal) {
        SubscriptionResponse response = subscriptionService.getMySubscription(principal.getId());
        return ApiResponse.success(response);
    }

    @DeleteMapping("/cancel")
    public ApiResponse<Void> cancel(@AuthenticationPrincipal UserPrincipal principal) {
        subscriptionService.cancelSubscription(principal.getId());
        return ApiResponse.success(null, "Subscription cancelled");
    }
}
