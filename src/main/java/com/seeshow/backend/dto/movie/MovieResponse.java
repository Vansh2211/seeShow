package com.seeshow.backend.dto.movie;

import java.time.LocalDate;

public record MovieResponse(
        Long id,
        String title,
        String description,
        Integer durationMinutes,
        String language,
        String genre,
        LocalDate releaseDate,
        String posterUrl,
        String certification
) {}