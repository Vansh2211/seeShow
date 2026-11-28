package com.seeshow.backend.dto.movie;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record MovieRequest (

    @NotBlank(message = "Movie title is required")
    @Size(max = 200)
    String title,

    @Size(max = 5000)
    String description,

    @NotNull(message = "Duration is required")
    @Min(value = 1, message = "Duration must be positive")
    @Max(value = 600, message = "Duration cannot exceed 600 minutes")
    Integer durationMinutes,

    @NotBlank(message = "Language is required")
    @Size(max = 50)
    String language,

    @NotBlank(message = "Genre is required")
    @Size(max = 100)
    String genre,

    @NotNull(message = "Release date is required")
    LocalDate releaseDate,

    @Size(max = 1000)
    String posterUrl,

    @NotBlank(message = "Certification is required")
    @Size(max = 20)
    String certification

    ){}
