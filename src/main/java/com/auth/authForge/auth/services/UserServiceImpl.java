package com.auth.authForge.auth.services;

import com.auth.authForge.auth.dtos.UserDto;
import com.auth.authForge.auth.dtos.UserRegisterDto;
import com.auth.authForge.auth.dtos.UserUpdatePassDto;
import com.auth.authForge.auth.dtos.UserUpdateDto;
import com.auth.authForge.auth.mappers.UserMapper;
import com.auth.authForge.auth.models.Role;
import com.auth.authForge.auth.models.User;
import com.auth.authForge.auth.repositories.RoleRepository;
import com.auth.authForge.auth.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public Optional<User> detailUser(Long id) {
        return userRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> DetailUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    @Transactional(readOnly = true)
    public UserDto mapperToDto(User user) {
        return mapper.toDto(user);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<User> listAll(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

    @Override
    @Transactional
    public User createUser(User user) {

        user.setRole(resolveRole(user));
        user.setPasswd(passwordEncoder.encode(user.getPasswd()));

        return userRepository.save(user);
    }

    @Override
    @Transactional
    public UserDto registerUser(UserRegisterDto dto) {
        User user = mapper.toEntity(dto);
        user.setPasswd(passwordEncoder.encode(dto.passwd()));
        user.setRole(resolveRole(user));
        return mapper.toDto(userRepository.save(user));
    }

    @Override
    @Transactional
    public void updateUserPasswd(UserUpdatePassDto dto, User user) {
        if (dto.passwd().equals(dto.confirmPasswd())){
            user.setPasswd(passwordEncoder.encode(dto.passwd()));
            userRepository.save(user);
        }
    }

    @Override
    @Transactional
    public User updateUser(UserUpdateDto dto, User user) {
        mapper.update(dto, user);
        return userRepository.save(user);
    }

    @Override
    public void updateUserEnabled(User user) {
        user.setEnabled(!user.isEnabled());
        userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }

    private Role resolveRole(User user) {
        String roleName = user.isAdmin() ? "ROLE_ADMIN" : "ROLE_USER"; //si se extiende en un futuro usar switch
        return roleRepository.findByName(roleName)
                .orElseThrow(() -> new RuntimeException("El rol especificado no se encontró: " + roleName));
    }
}
