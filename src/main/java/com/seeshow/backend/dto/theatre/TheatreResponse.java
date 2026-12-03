package com.seeshow.backend.dto.theatre;

import java.time.LocalDateTime;

public record TheatreResponse(
        Long id,
        String name,
        String address,
        String city,
        String state,
        String pincode,
        String contactNumber,
        Boolean active,
        LocalDateTime createdAt
) {
}
