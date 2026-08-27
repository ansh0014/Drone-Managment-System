package com.drone.management.user.service;

import com.drone.management.user.entity.User;
import com.drone.management.user.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

        public UserService(UserRepository userRepository) {
                this.userRepository = userRepository;
        }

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

    public User findByGoogleId(String googleId) {
        return userRepository.findByGoogleId(googleId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "User not found"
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