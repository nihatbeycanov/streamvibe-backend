package com.streamvibe.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PricingPlanResponse {
    private Long id;
    private String name;
    private String description;
    // price_monthly or price_yearly, depending on requested billing param
    private BigDecimal price;
    private List<PlanFeatureResponse> features;
}
