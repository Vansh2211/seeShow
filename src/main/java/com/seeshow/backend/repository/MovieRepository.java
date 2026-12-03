package com.seeshow.backend.repository;

import com.seeshow.backend.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

public interface MovieRepository extends
        JpaRepository<Movie,Long>,
        JpaSpecificationExecutor<Movie>{


}
