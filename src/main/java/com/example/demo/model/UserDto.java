package com.example.demo.model;

public record UserDto(Long id, String username, String fullName, String email, String[] roles) {}

