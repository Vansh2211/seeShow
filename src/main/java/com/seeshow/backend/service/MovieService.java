package com.seeshow.backend.service;

import com.seeshow.backend.dto.movie.MovieRequest;
import com.seeshow.backend.dto.movie.MovieResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface MovieService {

    MovieResponse createMovie(MovieRequest request);

    Page<MovieResponse> getAllMovies(
            String title,
            String genre,
            String language,
            String certification,
            Pageable pageable
    );

    MovieResponse getMovieById(Long id);

    MovieResponse updateMovie(Long id, MovieRequest request);

    void deleteMovie(Long id);
}
