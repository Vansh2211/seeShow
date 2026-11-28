package com.seeshow.backend.service.impl;

import com.seeshow.backend.dto.user.AdminUserResponse;
import com.seeshow.backend.dto.user.UserProfileResponse;
import com.seeshow.backend.dto.user.UpdateProfileRequest;
import com.seeshow.backend.entity.Role;
import com.seeshow.backend.entity.User;
import com.seeshow.backend.exception.BadRequestException;
import com.seeshow.backend.exception.ResourceNotFoundException;
import com.seeshow.backend.repository.UserRepository;
import com.seeshow.backend.service.UserService;
import java.util.*;
import java.util.stream.Collectors;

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

    @Override
    public List<AdminUserResponse> getAllUsers(){
        return userRepository.findAll()
                .stream()
                .map(user -> new AdminUserResponse(
                        user.getId(),
                        user.getFirstName(),
                        user.getLastName(),
                        user.getEmail(),
                        user.getPhoneNumber(),
                        user.isEnabled(),
                        user.getRoles()
                                .stream()
                                .map(Role::getName)
                                .collect(Collectors.toSet())
                )).toList();
    }

    @Override
    @Transactional
    public UserProfileResponse updateMyProfile(
            String email,
            UpdateProfileRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        // Check whether another user already owns this phone number
        if (!Objects.equals(user.getPhoneNumber(), request.phoneNumber())
                && userRepository.existsByPhoneNumber(request.phoneNumber())) {
            throw new BadRequestException("Phone number already exists");
        }

        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setPhoneNumber(request.phoneNumber());

        User updatedUser = userRepository.save(user);

        return new UserProfileResponse(
                updatedUser.getFirstName(),
                updatedUser.getLastName(),
                updatedUser.getEmail(),
                updatedUser.getPhoneNumber(),
                updatedUser.isEnabled()
        );
    }

    @Override
    @Transactional
    public AdminUserResponse updateUserStatus(
            Long userId,
            boolean enabled
    ){
        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        user.setEnabled(enabled);


        User updatedUser = userRepository.save(user);

        return new AdminUserResponse(
                updatedUser.getId(),
                updatedUser.getFirstName(),
                updatedUser.getLastName(),
                updatedUser.getEmail(),
                updatedUser.getPhoneNumber(),
                updatedUser.isEnabled(),
                updatedUser.getRoles()
                        .stream()
                        .map(Role::getName)
                        .collect(Collectors.toSet())
        );
    }
}