package com.seeshow.backend.service;

import com.seeshow.backend.dto.user.AdminUserResponse;
import com.seeshow.backend.dto.user.UserProfileResponse;
import com.seeshow.backend.dto.user.UpdateProfileRequest;
import java.util.*;

public interface UserService {

    UserProfileResponse getMyProfile(String email);

    UserProfileResponse updateMyProfile(String email, UpdateProfileRequest request);

    List<AdminUserResponse> getAllUsers();

    AdminUserResponse updateUserStatus(Long userId, boolean enabled);
}