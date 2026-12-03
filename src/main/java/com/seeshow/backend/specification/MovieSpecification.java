package com.seeshow.backend.specification;

import com.seeshow.backend.entity.Movie;
import org.springframework.data.jpa.domain.Specification;

public class MovieSpecification {

    public static Specification<Movie> hasTitle(String title){
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("title")),
                        "%" + title.toLowerCase() + "%"
                );
    }

    public static Specification<Movie> hasGenre(String genre){
        return  (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(
                       criteriaBuilder.lower(root.get("genre")),
                        genre.toLowerCase()
                );
    }

    public static Specification<Movie> hasLanguage(String language) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(
                        criteriaBuilder.lower(root.get("language")),
                        language.toLowerCase()
                );
    }

    public static Specification<Movie> hasCertification(String certification) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(
                        criteriaBuilder.lower(root.get("certification")),
                        certification.toLowerCase()
                );
    }
}
