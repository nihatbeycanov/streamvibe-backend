package com.streamvibe.service;

import com.streamvibe.dto.response.UserProfileResponse;

public interface UserService {

    UserProfileResponse getProfile(Long userId);
}
