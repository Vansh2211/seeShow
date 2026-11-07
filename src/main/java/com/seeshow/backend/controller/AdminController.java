package com.seeshow.backend.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @GetMapping("/dashboard")
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, String> adminDashboard(){
        return Map.of(
                "message", "Welcome to SeeShow Admin Dashboard!",
                "role", "ADMIN"
        );
    }
}
