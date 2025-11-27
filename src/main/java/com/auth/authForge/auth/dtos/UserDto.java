package com.auth.authForge.auth.dtos;

import lombok.Builder;

@Builder
public record UserDto(
        String name,
        String lastName,
        String username,
        RoleDto role,
        boolean enable
) {
}
