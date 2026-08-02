package com.streamvibe.service.impl;

import com.streamvibe.dto.response.PlanFeatureResponse;
import com.streamvibe.dto.response.PricingPlanResponse;
import com.streamvibe.entity.PlanFeature;
import com.streamvibe.entity.PricingPlan;
import com.streamvibe.repository.PricingPlanRepository;
import com.streamvibe.service.PricingPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PricingPlanServiceImpl implements PricingPlanService {

    private final PricingPlanRepository pricingPlanRepository;

    @Override
    public List<PricingPlanResponse> getPlans(String billing) {
        List<PricingPlan> plans = pricingPlanRepository.findAll();

        return plans.stream()
                .map(plan -> toResponse(plan, billing))
                .collect(Collectors.toList());
    }

    private PricingPlanResponse toResponse(PricingPlan plan, String billing) {
        // pick price_monthly or price_yearly depending on the billing query param
        BigDecimal price;
        if ("yearly".equalsIgnoreCase(billing)) {
            price = plan.getPriceYearly();
        } else {
            price = plan.getPriceMonthly();
        }

        List<PlanFeatureResponse> featureResponses = plan.getFeatures().stream()
                .map(this::toFeatureResponse)
                .collect(Collectors.toList());

        return PricingPlanResponse.builder()
                .id(plan.getId())
                .name(plan.getName())
                .description(plan.getDescription())
                .price(price)
                .features(featureResponses)
                .build();
    }

    private PlanFeatureResponse toFeatureResponse(PlanFeature feature) {
        return PlanFeatureResponse.builder()
                .id(feature.getId())
                .featureText(feature.getFeatureText())
                .build();
    }
}
