package com.seeshow.backend.dto.theatre;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record TheatreRequest(
        @NotBlank
        @Size(max = 150)
        String name,

        @NotBlank
        @Size(max = 255)
        String address,

        @NotBlank
        @Size(max = 100)
        String city,

        @NotBlank
        @Size(max = 100)
        String state,

        @NotBlank
        @Pattern(regexp = "^[0-9]{6}$",
                message = "Pincode must contain exactly 6 digits")
        String pincode,

        @Pattern(regexp = "^[0-9+\\-\\s]{7,20}$",
                message = "Invalid contact number")
        String contactNumber
) {
}
