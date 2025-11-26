package com.auth.authForge.auth.dtos;


import com.auth.authForge.auth.models.User;

public record UserUpdateDto (
        String name,
        String lastName,
        String username
){}
