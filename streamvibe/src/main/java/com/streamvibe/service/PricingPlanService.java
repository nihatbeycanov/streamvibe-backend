package com.streamvibe.service;

import com.streamvibe.dto.response.PricingPlanResponse;

import java.util.List;

public interface PricingPlanService {

    List<PricingPlanResponse> getPlans(String billing);
}
