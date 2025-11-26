package com.auth.authForge.auth.controllers;

import com.auth.authForge.auth.dtos.UserDto;
import com.auth.authForge.auth.dtos.UserRegisterDto;
import com.auth.authForge.auth.dtos.UserUpdatePassDto;
import com.auth.authForge.auth.dtos.UserUpdateDto;
import com.auth.authForge.auth.models.User;
import com.auth.authForge.auth.services.UserService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class UserController {

    @Autowired
    private UserService userService;

    @SecurityRequirement(name = "bearerAuth")
    @GetMapping("/users")
    private Page<User> listAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy
    ){
        final Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return userService.listAll(pageable);
    }

    @SecurityRequirement(name = "bearerAuth")
    @GetMapping("/profile")
    private ResponseEntity<?> myUserDetail(Authentication authentication){
        Optional<User> oUser = userService.myDetailUser(authentication.getName());
        if (oUser.isPresent()){
            return ResponseEntity.ok(userService.mapperToDto(oUser.orElseThrow()));
        }
        return ResponseEntity.notFound().build();
    }

    @SecurityRequirement(name = "bearerAuth")
    @GetMapping("/{id}")
    private ResponseEntity<?> userDetail(@PathVariable Long id){
        Optional<User> oUser = userService.detailUser(id);
        if (oUser.isPresent()){
            return ResponseEntity.ok(oUser.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @SecurityRequirement(name = "bearerAuth")
    @PostMapping("/admin/register")
    private ResponseEntity<?> userCreate(@Valid @RequestBody User user){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userService.createUser(user));
    }

    @PostMapping("/register")
    private ResponseEntity<?> userRegister(@Valid @RequestBody UserRegisterDto dto){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userService.registerUser(dto));
    }

    @SecurityRequirement(name = "bearerAuth")
    @PutMapping("/{id}")
    private ResponseEntity<?> updatePasswd(
            @Valid @RequestBody UserUpdatePassDto userPassDto,
            @PathVariable Long id
    ){
        Optional<User> oUser = userService.detailUser(id);
        if (oUser.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        if (userPassDto.passwd().equals(userPassDto.confirmPasswd())){
            userService.updateUserPasswd(userPassDto, oUser.orElseThrow());
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body("Se han actualizado los campos inicie sesión de nuevo");
        }
        return ResponseEntity.badRequest().body("Los campos no coinciden");
    }

    @SecurityRequirement(name = "bearerAuth")
    @PutMapping("/update/{id}")
    private ResponseEntity<?> updateUser(
            @Valid @RequestBody UserUpdateDto userUpdateDto,
            @PathVariable Long id
    ) {
        Optional<User> oUser = userService.detailUser(id);
        if (oUser.isPresent()) {
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(userService.updateUser(userUpdateDto, oUser.orElseThrow()));
        }
        return ResponseEntity.notFound().build();
    }

    @SecurityRequirement(name = "bearerAuth")
    @PutMapping("/update/my/profile")
    private ResponseEntity<?> updateMyUser(
            @Valid @RequestBody UserUpdateDto userUpdateDto,
            Authentication authentication
    ) {
        Optional<User> oUser = userService.myDetailUser(authentication.getName());
        if (oUser.isPresent()) {
            User user = userService.updateUser(userUpdateDto, oUser.orElseThrow());
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(userService.mapperToDto(user));
        }
        return ResponseEntity.notFound().build();
    }

    @SecurityRequirement(name = "bearerAuth")
    @PutMapping("/update/enable/{id}")
    private ResponseEntity<?> updateUserEnable(
            @PathVariable Long id
    ){
        Optional<User> oUser = userService.detailUser(id);
        if (oUser.isPresent()) {
            userService.updateUserEnabled(oUser.orElseThrow());
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body("Se han actualizado los campos inicie sesión de nuevo");
        }
        return ResponseEntity.notFound().build();
    }
}
