package com.drone.management.user.service;

import com.drone.management.user.entity.User;
import com.drone.management.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User findOrCreateGoogleUser(
            String googleId,
            String email,
            String name
    ) {

        return userRepository.findByGoogleId(googleId)
                .orElseGet(() -> createUser(
                        googleId,
                        email,
                        name
                ));
    }

    private User createUser(
            String googleId,
            String email,
            String name
    ) {

        User user = User.builder()
                .googleId(googleId)
                .email(email)
                .name(name)
                .role("USER")
                .build();

        return userRepository.save(user);
    }
}