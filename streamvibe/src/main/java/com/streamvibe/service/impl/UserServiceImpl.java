package com.streamvibe.service.impl;

import com.streamvibe.dto.response.SubscriptionResponse;
import com.streamvibe.dto.response.UserProfileResponse;
import com.streamvibe.dto.response.UserResponse;
import com.streamvibe.entity.User;
import com.streamvibe.entity.UserSubscription;
import com.streamvibe.exception.ResourceNotFoundException;
import com.streamvibe.repository.UserRepository;
import com.streamvibe.repository.UserSubscriptionRepository;
import com.streamvibe.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private static final String STATUS_ACTIVE = "ACTIVE";

    private final UserRepository userRepository;
    private final UserSubscriptionRepository userSubscriptionRepository;

    @Override
    public UserProfileResponse getProfile(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        UserResponse userResponse = UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .createdAt(user.getCreatedAt())
                .build();

        Optional<UserSubscription> activeSub = userSubscriptionRepository.findByUserIdAndStatus(userId, STATUS_ACTIVE);

        SubscriptionResponse subscriptionResponse = null;
        if (activeSub.isPresent()) {
            UserSubscription subscription = activeSub.get();
            subscriptionResponse = SubscriptionResponse.builder()
                    .id(subscription.getId())
                    .planName(subscription.getPlan().getName())
                    .billingCycle(subscription.getBillingCycle())
                    .status(subscription.getStatus())
                    .startDate(subscription.getStartDate())
                    .endDate(subscription.getEndDate())
                    .build();
        }

        return UserProfileResponse.builder()
                .user(userResponse)
                .subscription(subscriptionResponse)
                .build();
    }
}
