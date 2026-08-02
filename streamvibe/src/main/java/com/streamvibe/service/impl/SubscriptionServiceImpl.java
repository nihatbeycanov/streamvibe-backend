package com.streamvibe.service.impl;

import com.streamvibe.dto.request.SubscribeRequest;
import com.streamvibe.dto.response.SubscriptionResponse;
import com.streamvibe.entity.PricingPlan;
import com.streamvibe.entity.SubscriptionHistory;
import com.streamvibe.entity.User;
import com.streamvibe.entity.UserSubscription;
import com.streamvibe.exception.ConflictException;
import com.streamvibe.exception.ResourceNotFoundException;
import com.streamvibe.repository.PricingPlanRepository;
import com.streamvibe.repository.SubscriptionHistoryRepository;
import com.streamvibe.repository.UserRepository;
import com.streamvibe.repository.UserSubscriptionRepository;
import com.streamvibe.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SubscriptionServiceImpl implements SubscriptionService {

    private static final String STATUS_ACTIVE = "ACTIVE";
    private static final String STATUS_CANCELLED = "CANCELLED";

    private final UserSubscriptionRepository userSubscriptionRepository;
    private final SubscriptionHistoryRepository subscriptionHistoryRepository;
    private final PricingPlanRepository pricingPlanRepository;
    private final UserRepository userRepository;

    @Override
    public SubscriptionResponse subscribe(Long userId, SubscribeRequest request) {
        Optional<UserSubscription> activeSub = userSubscriptionRepository.findByUserIdAndStatus(userId, STATUS_ACTIVE);
        if (activeSub.isPresent()) {
            throw new ConflictException("You already have an active subscription");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        PricingPlan plan = pricingPlanRepository.findById(request.getPlanId())
                .orElseThrow(() -> new ResourceNotFoundException("Plan not found with id: " + request.getPlanId()));

        LocalDate startDate = LocalDate.now();
        LocalDate endDate;
        if ("yearly".equalsIgnoreCase(request.getBillingCycle())) {
            endDate = startDate.plusYears(1);
        } else {
            endDate = startDate.plusMonths(1);
        }

        UserSubscription subscription = new UserSubscription();
        subscription.setUser(user);
        subscription.setPlan(plan);
        subscription.setBillingCycle(request.getBillingCycle());
        subscription.setStatus(STATUS_ACTIVE);
        subscription.setStartDate(startDate);
        subscription.setEndDate(endDate);

        UserSubscription saved = userSubscriptionRepository.save(subscription);

        return toResponse(saved);
    }

    @Override
    public SubscriptionResponse getMySubscription(Long userId) {
        UserSubscription subscription = userSubscriptionRepository.findByUserIdAndStatus(userId, STATUS_ACTIVE)
                .orElseThrow(() -> new ResourceNotFoundException("No active subscription found"));
        return toResponse(subscription);
    }

    @Override
    public void cancelSubscription(Long userId) {
        UserSubscription subscription = userSubscriptionRepository.findByUserIdAndStatus(userId, STATUS_ACTIVE)
                .orElseThrow(() -> new ResourceNotFoundException("No active subscription found"));

        // copy the record into subscription_history before updating status
        SubscriptionHistory history = new SubscriptionHistory();
        history.setUser(subscription.getUser());
        history.setPlan(subscription.getPlan());
        history.setBillingCycle(subscription.getBillingCycle());
        history.setStatus(STATUS_CANCELLED);
        history.setStartDate(subscription.getStartDate());
        history.setEndDate(subscription.getEndDate());
        history.setCancelledAt(LocalDateTime.now());
        subscriptionHistoryRepository.save(history);

        subscription.setStatus(STATUS_CANCELLED);
        userSubscriptionRepository.save(subscription);
    }

    private SubscriptionResponse toResponse(UserSubscription subscription) {
        return SubscriptionResponse.builder()
                .id(subscription.getId())
                .planName(subscription.getPlan().getName())
                .billingCycle(subscription.getBillingCycle())
                .status(subscription.getStatus())
                .startDate(subscription.getStartDate())
                .endDate(subscription.getEndDate())
                .build();
    }
}
