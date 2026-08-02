package com.streamvibe.controller;

import com.streamvibe.dto.ApiResponse;
import com.streamvibe.dto.response.PricingPlanResponse;
import com.streamvibe.service.PricingPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plans")
@RequiredArgsConstructor
public class PlanController {

    private final PricingPlanService pricingPlanService;

    @GetMapping
    public ApiResponse<List<PricingPlanResponse>> getPlans(
            @RequestParam(name = "billing", required = false, defaultValue = "monthly") String billing) {
        List<PricingPlanResponse> plans = pricingPlanService.getPlans(billing);
        return ApiResponse.success(plans);
    }
}
