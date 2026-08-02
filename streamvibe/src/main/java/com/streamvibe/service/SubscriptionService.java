package com.streamvibe.service;

import com.streamvibe.dto.request.SubscribeRequest;
import com.streamvibe.dto.response.SubscriptionResponse;

public interface SubscriptionService {

    SubscriptionResponse subscribe(Long userId, SubscribeRequest request);

    SubscriptionResponse getMySubscription(Long userId);

    void cancelSubscription(Long userId);
}
