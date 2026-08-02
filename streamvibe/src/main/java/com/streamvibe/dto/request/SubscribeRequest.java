package com.streamvibe.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SubscribeRequest {

    @NotNull(message = "Plan id is required")
    private Long planId;

    // monthly or yearly
    @NotBlank(message = "Billing cycle is required")
    private String billingCycle;
}
