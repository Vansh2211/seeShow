package com.seeshow.backend.entity;

import com.seeshow.backend.exception.BadRequestException;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "movies")
@Getter
@Setter
public class Movie extends BaseEntity {

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private Integer durationMinutes;

    @Column(nullable = false, length = 50)
    private String language;

    @Column(nullable = false, length = 100)
    private String genre;

    @Column(nullable = false)
    private LocalDate releaseDate;

    @Column(length = 1000)
    private String posterUrl;

    @Column(nullable = false, length = 20)
    private String certification;
}
