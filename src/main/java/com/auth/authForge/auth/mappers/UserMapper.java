package com.auth.authForge.auth.mappers;

import com.auth.authForge.auth.dtos.RoleDto;
import com.auth.authForge.auth.dtos.UserDto;
import com.auth.authForge.auth.dtos.UserRegisterDto;
import com.auth.authForge.auth.dtos.UserUpdateDto;
import com.auth.authForge.auth.models.Role;
import com.auth.authForge.auth.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    @Autowired
    private RoleMapper roleMapper;

    public void update(UserUpdateDto dto, User user) {
        if (dto.username() != null && !dto.username().isBlank()) {
            user.setUsername(dto.username());
        }
        if (dto.lastName() != null && !dto.lastName().isBlank()) {
            user.setLastName(dto.lastName());
        }
        if (dto.name() != null && !dto.name().isBlank()) {
            user.setName(dto.name());
        }
    }

    public UserDto toDto(User user){
        return UserDto.builder()
                .name(user.getName())
                .lastName(user.getLastName())
                .username(user.getUsername())
                .role(roleMapper.toRoleDto(user.getRole()))
                .enable(user.isEnabled())
                .build();
    }

    public User toEntity(UserRegisterDto dto){
        return User.builder()
                .name(dto.name())
                .lastName(dto.lastName())
                .username(dto.username())
                .build();
    }

}
