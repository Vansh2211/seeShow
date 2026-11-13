package com.seeshow.backend.dto.user;

public record UserProfileResponse(
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        boolean enabled
) {}