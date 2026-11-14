package com.seeshow.backend.dto.user;

import java.util.Set;

public record AdminUserResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        boolean enabled,
        Set<String> roles
) {
}
