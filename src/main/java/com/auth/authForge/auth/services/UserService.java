package com.auth.authForge.auth.services;

import com.auth.authForge.auth.dtos.UserDto;
import com.auth.authForge.auth.dtos.UserRegisterDto;
import com.auth.authForge.auth.dtos.UserUpdatePassDto;
import com.auth.authForge.auth.dtos.UserUpdateDto;
import com.auth.authForge.auth.models.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface UserService {

    Optional<User> detailUser(Long id);

    Optional<User> DetailUserByUsername(String name);

    UserDto mapperToDto(User user);

    Page<User> listAll(Pageable pageable);

    User createUser(User user);

    UserDto registerUser(UserRegisterDto userRegisterDto);

    User updateUser(UserUpdateDto userUpdateDto, User user);

    void updateUserEnabled(User user);

    void updateUserPasswd(UserUpdatePassDto userPassDto, User user);

    boolean existsByUsername(String username);
}
