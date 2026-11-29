package com.seeshow.backend.service;

import com.seeshow.backend.dto.movie.MovieRequest;
import com.seeshow.backend.dto.movie.MovieResponse;

import java.util.List;

public interface MovieService {

    MovieResponse createMovie(MovieRequest request);

    List<MovieResponse> getAllMovies();

    MovieResponse getMovieById(Long id);

    MovieResponse updateMovie(Long id, MovieRequest request);

    void deleteMovie(Long id);
}
