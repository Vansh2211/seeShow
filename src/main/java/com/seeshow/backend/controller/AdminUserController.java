package com.seeshow.backend.controller;

import com.seeshow.backend.dto.user.AdminUserResponse;
import com.seeshow.backend.entity.User;
import com.seeshow.backend.repository.UserRepository;
import com.seeshow.backend.service.UserService;

import jakarta.validation.constraints.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/admin/users")
@PreAuthorize("hasRole('ADMIN')")
public class AdminUserController {

    private final UserService userService;

    public AdminUserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<AdminUserResponse>> getAllUsers(){
        return  ResponseEntity.ok(userService.getAllUsers());
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<AdminUserResponse> updateUserStatus(
            @PathVariable Long id,
            @RequestParam @NotNull Boolean enabled) {

        return ResponseEntity.ok(
                userService.updateUserStatus(id, enabled)
        );
    }

}
