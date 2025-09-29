package com.example.demo.controller;


import com.example.demo.model.UserDto;
import com.example.demo.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final UserService userService;
    public UserController(UserService userService) { this.userService = userService; }

    @GetMapping("/api/user")
    public UserDto currentUser(Authentication authentication) {
        String username = authentication.getName();
        return userService.getByUsername(username);
    }
}
