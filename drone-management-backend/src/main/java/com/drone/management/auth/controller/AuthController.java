package com.drone.management.auth.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class AuthController {

    @GetMapping("/api/auth/me")
    public Map<String, Object> currentUser(
            Authentication authentication
    ) {

        OAuth2User oauth2User =
                (OAuth2User) authentication.getPrincipal();

        return Map.of(
                "authenticated", authentication.isAuthenticated(),
                "name", oauth2User.getAttribute("name"),
                "email", oauth2User.getAttribute("email"),
                "googleId", oauth2User.getAttribute("sub")
        );
    }
}