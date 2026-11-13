package com.seeshow.backend.service;

import com.seeshow.backend.dto.user.UserProfileResponse;

public interface UserService {

    UserProfileResponse getMyProfile(String email);
}