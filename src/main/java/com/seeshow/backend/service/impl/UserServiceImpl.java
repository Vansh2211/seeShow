package com.seeshow.backend.service.impl;

import com.seeshow.backend.dto.user.UserProfileResponse;
import com.seeshow.backend.entity.User;
import com.seeshow.backend.exception.ResourceNotFoundException;
import com.seeshow.backend.repository.UserRepository;
import com.seeshow.backend.service.UserService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserProfileResponse getMyProfile(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        return new UserProfileResponse(
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getPhoneNumber(),
                user.isEnabled()
        );
    }
}