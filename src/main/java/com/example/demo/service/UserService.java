package com.example.demo.service;


import com.example.demo.model.UserDto;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) { this.userRepository = userRepository; }

    public UserDto getByUsername(String username) {
        var ua = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        String[] roles = ua.getRoles().split(",");
        return new UserDto(ua.getId(), ua.getUsername(), ua.getFullName(), ua.getEmail(), roles);
    }
}