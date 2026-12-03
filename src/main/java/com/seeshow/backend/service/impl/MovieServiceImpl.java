package com.seeshow.backend.service.impl;


import com.seeshow.backend.dto.movie.MovieRequest;
import com.seeshow.backend.dto.movie.MovieResponse;
import com.seeshow.backend.entity.Movie;
import com.seeshow.backend.exception.ResourceNotFoundException;
import com.seeshow.backend.repository.MovieRepository;
import com.seeshow.backend.service.MovieService;
import com.seeshow.backend.specification.MovieSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;

    public MovieServiceImpl(MovieRepository movieRepository){
        this.movieRepository = movieRepository;
    }

    @Override
    @Transactional
    public MovieResponse createMovie(MovieRequest request){

        Movie movie = new Movie();

        movie.setTitle(request.title());
        movie.setDescription(request.description());
        movie.setDurationMinutes(request.durationMinutes());
        movie.setLanguage(request.language());
        movie.setGenre(request.genre());
        movie.setReleaseDate(request.releaseDate());
        movie.setPosterUrl(request.posterUrl());
        movie.setCertification(request.certification());

        Movie savedMovie = movieRepository.save(movie);

        return mapToResponse(savedMovie);
    }

    @Override
    public Page<MovieResponse> getAllMovies(
            String title,
            String genre,
            String language,
            String certification,
            Pageable pageable
    ){
        Specification<Movie> specification =
                (root, query, criteriaBuilder) -> criteriaBuilder.conjunction();

        if(title != null && !title.isBlank()){
            specification = specification.and(
                    MovieSpecification.hasTitle(title.trim())
            );
        }

        if (genre != null && !genre.isBlank()) {
            specification = specification.and(
                    MovieSpecification.hasGenre(genre.trim())
            );
        }

        if (language != null && !language.isBlank()) {
            specification = specification.and(
                    MovieSpecification.hasLanguage(language.trim())
            );
        }

        if (certification != null && !certification.isBlank()) {
            specification = specification.and(
                    MovieSpecification.hasCertification(
                            certification.trim()
                    )
            );
        }

        return movieRepository.findAll(specification,pageable)
                .map(this::mapToResponse);
    }

    @Override
    public MovieResponse getMovieById(Long id){
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Movie not found"));

        return mapToResponse(movie);
    }

    @Override
    @Transactional
    public MovieResponse updateMovie(Long id, MovieRequest request){

        Movie movie = movieRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Movie not found"));

        movie.setTitle(request.title());
        movie.setDescription(request.description());
        movie.setDurationMinutes(request.durationMinutes());
        movie.setLanguage(request.language());
        movie.setGenre(request.genre());
        movie.setReleaseDate(request.releaseDate());
        movie.setPosterUrl(request.posterUrl());
        movie.setCertification(request.certification());

        Movie updatedMovie = movieRepository.save(movie);

        return mapToResponse(updatedMovie);
    }

    @Override
    @Transactional
    public void deleteMovie(Long id) {

        Movie movie = movieRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Movie not found"));

        movieRepository.delete(movie);
    }

    private MovieResponse mapToResponse(Movie movie){

        return new MovieResponse(
                movie.getId(),
                movie.getTitle(),
                movie.getDescription(),
                movie.getDurationMinutes(),
                movie.getLanguage(),
                movie.getGenre(),
                movie.getReleaseDate(),
                movie.getPosterUrl(),
                movie.getCertification()
        );
    }
}
