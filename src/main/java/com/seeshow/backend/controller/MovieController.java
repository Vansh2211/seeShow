package com.seeshow.backend.controller;

import com.seeshow.backend.dto.movie.MovieRequest;
import com.seeshow.backend.dto.movie.MovieResponse;
import com.seeshow.backend.service.MovieService;
import jakarta.validation.Valid;
import jdk.jfr.Label;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.*;


@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService){
        this.movieService = movieService;
    }

    //Create movie - Admin only
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MovieResponse> createMovie(
            @Valid @RequestBody MovieRequest request
    ){
        MovieResponse response = movieService.createMovie(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    //Get all movies - Public
    @GetMapping
    public ResponseEntity<Page<MovieResponse>> getAllMovies(
            @RequestParam(required = false) String title,

            @RequestParam(required = false) String genre,

            @RequestParam(required = false) String language,

            @RequestParam(required = false) String certification,

            @PageableDefault(size = 10,sort = "id",
                    direction = Sort.Direction.DESC)
            Pageable pageable) {

        return ResponseEntity.ok(movieService.getAllMovies(
                title,
                genre,
                language,
                certification,
                pageable
        ));
    }

    //Get all movies by id - Public
    @GetMapping("/{id}")
    public ResponseEntity<MovieResponse> getMovieById(
            @PathVariable Long id
    ){
        return ResponseEntity.ok(movieService.getMovieById(id));
    }

    //Update movie - Admin only
    @PostMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MovieResponse> updateMovie(
            @PathVariable Long id,
            @Valid @RequestBody MovieRequest request
    ){
        return ResponseEntity.ok(
                movieService.updateMovie(id,request)
        );
    }

    //Delete movie - Admin only
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteMovie(
            @PathVariable Long id
    ){
        movieService.deleteMovie(id);

        return ResponseEntity.noContent().build();
    }
}
