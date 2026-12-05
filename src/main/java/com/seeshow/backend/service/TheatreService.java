package com.seeshow.backend.service;

import com.seeshow.backend.dto.theatre.TheatreRequest;
import com.seeshow.backend.dto.theatre.TheatreResponse;

import java.util.List;

public interface TheatreService {

    TheatreResponse createTheatre(TheatreRequest request);

    List<TheatreResponse> getAllTheatres();

    TheatreResponse getTheatreById(Long id);

    TheatreResponse updateTheatre(Long id, TheatreRequest request);

    void deactivateTheatre(Long id);
}
