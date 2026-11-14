package com.seeshow.backend.service;

import com.seeshow.backend.dto.user.UserProfileResponse;
import com.seeshow.backend.dto.user.UpdateProfileRequest;

public interface UserService {

    UserProfileResponse getMyProfile(String email);

    UserProfileResponse updateMyProfile(String email, UpdateProfileRequest request);
}