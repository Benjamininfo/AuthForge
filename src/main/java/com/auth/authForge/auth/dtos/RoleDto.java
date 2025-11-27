package com.auth.authForge.auth.dtos;

import lombok.Builder;

@Builder
public record RoleDto (
        boolean isAdmin,
        boolean isUser
){}
