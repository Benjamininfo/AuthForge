package com.auth.authForge.auth.mappers;

import com.auth.authForge.auth.dtos.RoleDto;
import com.auth.authForge.auth.models.Role;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class RoleMapper {
    public RoleDto toRoleDto(Role roles){
        boolean isAdmin = roles.getName().contains("ROLE_ADMIN");
        boolean isUser = roles.getName().contains("ROLE_USER");
        return RoleDto.builder()
                .isAdmin(isAdmin)
                .isUser(isUser)
                .build();
    }
}
