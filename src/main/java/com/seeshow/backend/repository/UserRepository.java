package com.seeshow.backend.repository;

import com.seeshow.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByEmail(String email);
    List<User> findAll();

    boolean existsByEmail(String email);

    boolean existsByPhoneNumber(String phoneNumber);
}
